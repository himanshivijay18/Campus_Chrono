package com.campus.fold;

import java.security.Principal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
//import org.json.JSONArray;
//import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpSession;

@Controller
public class MainController {

    private final CampusEventApplication campusEventApplication;

 

    @Autowired
    private StudentRepository studentrepo;

    @Autowired
    private SocietyRepository societyrepo;

    @Autowired
    private ActivityRepository activityrepo;

    @Autowired
    private AiService aiService;
    private String studentInterest;
    private List<String> activityList;
    
    MainController(CampusEventApplication campusEventApplication) {
        this.campusEventApplication = campusEventApplication;
    }

    @PostMapping("/setInput")
    @ResponseBody
    public String setInput(@RequestBody Map<String, Object> request) {

        this.studentInterest = (String) request.get("interest");
        this.activityList = (List<String>) request.get("activities");

        return "Input stored!";
    }
    
    @GetMapping("/getRecommendation")
    @ResponseBody
    public String getRecommendation() {

        if (studentInterest == null || activityList == null) {
            return "Please send input first!";
        }

        return aiService.getRecommendations(studentInterest, activityList);
    }
 
   
    @GetMapping("/ai/recommend/{rollNo}")
    @ResponseBody
    public String recommend(@PathVariable String rollNo) {

        // 🔹 Fetch student
        Student student = studentrepo.findByRollNo(rollNo);

        if (student == null) {
            return "Student not found";
        }

        String interests = student.getInterest();

        // 🔹 Fetch activities
        List<Activity> activities = (List<Activity>) activityrepo.findAll();

        // ✅ Convert Activity → String list
        List<String> activityList = new ArrayList<>();
        for (Activity act : activities) {
            activityList.add(
                    act.getName() + " - " + act.getDescription()
            );
        }

        // ✅ Call AI correctly
        return aiService.getRecommendations(interests, activityList);
    }
    //home page
    @GetMapping("/")
    public String index() {
        return "index";
    }
    
    @GetMapping("/UpdateSociety")
    public String updateSociety() {
        return "society-profile";
    }
//    
//    @RequestMapping("/adminDash")
//    public String adminDashboard(Model model) {
//    	long totalStudent = studentrepo.count();
//    	long totalSociety = societyrepo.count();
//    	long totalActivity = activityrepo.count();
//    	List<Student> students = (List<Student>) studentrepo.findAll();
//    	List<Society> societies = (List<Society>) societyrepo.findAll();
//    	List<Activity> activities = (List<Activity>) activityrepo.findAll();
//    	model.addAttribute("students" , students);
//    	model.addAttribute("societies", societies);   
//    	model.addAttribute("activities" , activities);
//    	model.addAttribute("totalSociety" , totalSociety);
//    	model.addAttribute("totalActivity", totalActivity);   
//    	model.addAttribute("totalStudent" , totalStudent);
//    	return "adminDashboard";
//    }

    @GetMapping("/adminDash")
    public String adminDashboard( @RequestParam(required = false) String studentKeyword,
            @RequestParam(required = false) String activityKeyword,
            @RequestParam(required = false) String societyKeyword,Model model) {

        List<Activity> activities ;
        List<Student> students ;
        List<Society> societies;

       if(studentKeyword != null && !studentKeyword.isEmpty()) {
    	   students = (List<Student>) studentrepo.findByRollNoContainingIgnoreCase(studentKeyword);
       }else {
    	   students = (List<Student>) studentrepo.findAll();
       }
       
       if(societyKeyword != null && !societyKeyword.isEmpty()) {
    	    societies = (List<Society>) societyrepo.findByNameContainingIgnoreCase(societyKeyword);
    	}else {
    	   societies = (List<Society>) societyrepo.findAll();
       }
       
       if(activityKeyword != null && !activityKeyword.isEmpty()) {
    	   activities =  (List<Activity>) activityrepo.findByNameContainingIgnoreCase(activityKeyword);

       }else {
    	   activities = (List<Activity>) activityrepo.findAllWithUpdatedStatus();
       }
       model.addAttribute("activities", activities);
       model.addAttribute("students", students);
       model.addAttribute("societies", societies);

       model.addAttribute("totalStudent", students.size());
       model.addAttribute("totalSociety", societies.size());
       model.addAttribute("totalActivity", activities.size());

        return "adminDashboard";
    }
    // Student sign-in 
    @GetMapping("/inStudent")
    public String signInStudent() { return "signInStudent"; }
    
    @GetMapping("/profileSociety")
    public String SocietyProfile(HttpSession session , Model model) {
    	Society loggedInSociety = (Society) session.getAttribute("loggedInSociety");
    	 // 🔐 session check
        if (loggedInSociety == null) {
            return "redirect:/loginSociety";
        }
    	Society society = societyrepo.findByName(loggedInSociety.getName());
    	model.addAttribute("loggedInSociety" , loggedInSociety);

    	model.addAttribute("society" , society);

    	return "society-profile"; }
    
    
    @PostMapping("/updateSocietyProfile")
    public String updateSociety(@RequestParam("coordinatorName") String coordinatorName, 
    		@RequestParam("presidentName") String presidentName,
    		@RequestParam("presidentClass") String presidentClass,
    		@RequestParam("vicePresidentName") String vicePresidentName,
    		@RequestParam("vicePresidentClass") String vicePresidentClass , HttpSession session) {
    	
    	Society loggedInSociety = (Society) session.getAttribute("loggedInSociety");
    	
    	if(loggedInSociety == null) {
    		return "redirect:/upSociety";
    	}
    	
    	Society society = societyrepo.findById(loggedInSociety.getId()).orElse(null);
    	
    	society.setCoordinatorName(coordinatorName);
    	society.setPresidentName(presidentName);
    	society.setPresidentClass(presidentClass);
    	society.setVicePresidentName(vicePresidentName);
    	society.setVicePresidentClass(vicePresidentClass);
    	
    	societyrepo.save(society);
    	
    	session.setAttribute("loggedInSociety", society);
    	return "redirect:/society-profile";
    }
    
    @GetMapping("/society-profile")
    public String societyProfile(HttpSession session, Model model) {

        Society loggedInSociety = (Society) session.getAttribute("loggedInSociety");

        if (loggedInSociety == null) {
            return "redirect:/inSociety"; // or login page
        }

        Society society = societyrepo.findById(loggedInSociety.getId()).orElse(null);
        model.addAttribute("society", society);

        return "society-profile"; //file name (society-profile.html)
    }
    

   
    @GetMapping("/upStudent")
    public String signUpStudent() { return "signUpStudent"; }

    // Society sign-in
    @GetMapping("/inSociety")
    public String signInSociety() { return "signInSociety"; }

    @GetMapping("/upSociety")
    public String signUpSociety() { return "signUpSociety"; }

    // Admin sign in
    @GetMapping("/inAdmin")
    public String admin() { return "admin"; }
    @PostMapping("/adminLogin")
    public String adminLogin(@RequestParam("username") String username,
                             @RequestParam("password") String password,
                             HttpSession session) {

        String adminUser = "admin";
        String adminPass = "12345";

        if(username.equals(adminUser) && password.equals(adminPass)) {
            session.setAttribute("admin", username);
            return "redirect:/adminDash";
        }

        return "redirect:/inAdmin";
    }


 // Create student
    @PostMapping("/createstu")
    public String createStu(@RequestParam("rollNo") String rollNo,
                            @RequestParam("name") String name,
                            @RequestParam("department") String department,
                            @RequestParam("interests") List<String> interests,
                            @RequestParam("password") String password,
                            @RequestParam("email") String email,
                            HttpSession session) {

        // Convert list to comma separated string
        String interestString = String.join(",", interests);

        // Correct constructor order
        Student student = new Student(rollNo, name, department, interestString, email, password);

        Student savedStudent = studentrepo.save(student);
        session.setAttribute("loggedinstudent", savedStudent);

        return "redirect:/Students";
    }

    
    @PostMapping("/createsociety")
    public String createSociety(HttpSession session,
                                @RequestParam("name") String name,
                                @RequestParam("email") String email,
                                @RequestParam("password") String password) {

        Society society = new Society(name, password, email);
        Society savedSociety = societyrepo.save(society);

        session.setAttribute("loggedInSociety", savedSociety); // FIXED

        return "redirect:/Society";
    }

    
    
//    @GetMapping("/Students")
//    public String studentPage1(
//            @RequestParam(required = false) String activityKeyword,
//            HttpSession session,
//            Model model) {
//
//        Student loggedinStudent =
//                (Student) session.getAttribute("loggedinstudent");
//
//        if (loggedinStudent == null) {
//            return "redirect:/upStudent";
//        }
//
//        List<Activity> activities;
//
//        // SEARCH LOGIC
//        if(activityKeyword != null && !activityKeyword.isEmpty()){
//
//            activities = activityrepo
//                    .findByNameContainingIgnoreCase(activityKeyword);
//
//        }else{
//
//            activities = (List<Activity>) activityrepo.findAllWithUpdatedStatus();
//
//        }
//
//        System.out.println("Keyword: " + activityKeyword);
//        System.out.println("Activities found: " + activities.size());
//
//        model.addAttribute("student", loggedinStudent);
//        model.addAttribute("activities", activities);
//
//        return "Student";
//    
//    }
    @GetMapping("/Students")
    public String studentPage1(
            @RequestParam(required = false) String activityKeyword,
            HttpSession session,
            Model model) {

        Student loggedinStudent =
                (Student) session.getAttribute("loggedinstudent");

        if (loggedinStudent == null) {
            return "redirect:/upStudent";
        }

        List<Activity> activities;

        // 🔹 SEARCH
        if(activityKeyword != null && !activityKeyword.isEmpty()){
            activities = activityrepo.findByNameContainingIgnoreCase(activityKeyword);
        } else {
            activities = (List<Activity>) activityrepo.findAllWithUpdatedStatus();
        }

        // 🔥 STEP 1: Get interest
        String interest = loggedinStudent.getInterest();

        // 🔥 STEP 2: Send FULL activity data to AI
        List<String> activityList = new ArrayList<>();
        for (Activity act : activities) {
            activityList.add(
                    "Name: " + act.getName() +
                    ", Date: " + act.getDate() +
                    ", Venue: " + act.getVenue() +
                    ", Description: " + act.getDescription()
            );
        }

        // 🔥 STEP 3: Call AI
        String result = aiService.getRecommendations(interest, activityList);

        // 🔥 STEP 4: Parse JSON
        List<Map<String, String>> recList = new ArrayList<>();

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(result);

            for (JsonNode node : root) {
                Map<String, String> rec = new HashMap<>();

                rec.put("name", node.get("name").asText());
                rec.put("date", node.get("date").asText());
                rec.put("venue", node.get("venue").asText());
                rec.put("reason", node.get("reason").asText());

                recList.add(rec);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // 🔥 STEP 5: Send to frontend
        model.addAttribute("student", loggedinStudent);
        model.addAttribute("activities", activities);
        model.addAttribute("recommendations", recList);

        return "Student";
    }
//
//    // Create activity
//    @PostMapping("/createActivity")
//    public String createActivity(@RequestParam("name") String name,
//                                 @RequestParam("date") String date,
//                                 @RequestParam("venue") String venue,
//                                 @RequestParam("time") String time,
//                                 @RequestParam("description") String description,
//                                 @RequestParam("category") String category,
//                                 @RequestParam("status") String status,
//                                 @RequestParam("registrationLink") String registrationLink,
//                                 HttpSession session) {
//
//        Society loggedInSociety = (Society) session.getAttribute("loggedinsociety");
//        if (loggedInSociety == null) {
//            return "redirect:/upSociety";
//        }
//
//        Activity activity = new Activity(name, date, venue, time, description, category, status, registrationLink);
//        activityrepo.save(activity);
//
//        
//        return "redirect:/Society";
//    }
    @PostMapping("/createActivity")
    public String createActivity(
            @RequestParam("name") String name,
            @RequestParam("date") String date,
            @RequestParam("venue") String venue,
            @RequestParam("time") String time,
            @RequestParam("description") String description,
            @RequestParam("category") String category,
            @RequestParam("status") String status,
            @RequestParam("registrationLink") String registrationLink,
            HttpSession session) {

        Society loggedInSociety = (Society) session.getAttribute("loggedInSociety");

        if (loggedInSociety == null) {
            return "redirect:/upSociety";
        }

        Activity activity = new Activity(name, date, venue, time, description, category, status, registrationLink);

        activityrepo.save(activity);

        sendEmailToAllStudents(activity); // ⭐ email function

        return "redirect:/Society";
    }
    
    @Autowired
    private EmailService emailService;

    public void sendEmailToAllStudents(Activity activity){

        List<Student> students = (List<Student>) studentrepo.findAll();

        for(Student student : students){

            String subject = "New Campus Activity: " + activity.getName();

            String message =
                    "Hello " + student.getName() + ",\n\n" +
                    "A new activity has been added in the campus.\n\n" +
                    "Activity: " + activity.getName() + "\n" +
                    "Date: " + activity.getDate() + "\n" +
                    "Venue: " + activity.getVenue() + "\n" +
                    "Time: " + activity.getTime() + "\n\n" +
                    "Register here: " + activity.getRegistrationLink();

            emailService.sendEmail(student.getEmail(), subject, message);
        }
    }

    
    @PostMapping("/StudentIn")
    public String StudentIn(Model model,
            @RequestParam("rollNo") String rollNo,
            @RequestParam("password") String password,
            @RequestParam(value = "category", required = false) String category,
            HttpSession session) {

        Student student = studentrepo.findByRollNoAndPassword(rollNo, password);

        if (student == null) {
        	model.addAttribute("error", "Account not registered or invalid credentials!");
            return "signInStudent"; // stay on same page
        }

        List<Activity> activities;

        if (category == null || category.isEmpty()) {
            activities = (List<Activity>) activityrepo.findAllWithUpdatedStatus();
        } else {
            activities = activityrepo.findByCategory(category);
        }

        session.setAttribute("loggedinstudent", student);
        session.setAttribute("selectedCategory", category);

        return "redirect:/Students";
    }
    
    @PostMapping("/SocietyIn")
    public String SocietyIn(Model model,
            @RequestParam("name") String name,
            @RequestParam("password") String password,
            HttpSession session) {

        Society society = societyrepo.findByNameAndPassword(name, password);

        if (society == null) {
            // Show friendly error message instead of redirecting
            model.addAttribute("error", "Account not registered or invalid credentials!");
            return "signInSociety";
        }

        session.setAttribute("loggedInSociety", society);
        return "redirect:/Society";
    }
    
 // Society page (show activity )
    @GetMapping("/Society")
    public String societyPage(HttpSession session, Model model) {

        Society loggedInSociety = (Society) session.getAttribute("loggedInSociety");
        if (loggedInSociety == null) {
            return "redirect:/upSociety";
        }

        List<Activity> activities = activityrepo.findAllBySociety(loggedInSociety.getName());

        model.addAttribute("society", loggedInSociety);
        model.addAttribute("activities", activities);

        return "Society";
    }
    
    @GetMapping("/allSocieties")
    public String ListAll(Model model) {
    	List<Society> society = (List<Society>) societyrepo.findAll();
    	model.addAttribute("society" , society);
    	return "Student";
    	}
    
  

    
    
  
    
    
}
