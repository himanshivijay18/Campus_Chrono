package com.campus.fold;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.*;

@Service
public class AiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final String GEMINI_URL =
            "https://generativelanguage.googleapis.com/v1/models/gemini-2.5-flash:generateContent?key=";

    public String getRecommendations(String interest, List<String> activities) {

        RestTemplate restTemplate = new RestTemplate();

        // 🔥 Build activity text
        StringBuilder activityText = new StringBuilder();
        for (String act : activities) {
            activityText.append("- ").append(act).append("\n");
        }

        // 🔥 PROMPT (IMPORTANT)
        String prompt = "You are an AI recommendation system.\n\n" +
                "Student Interest: " + interest + "\n\n" +
                "Activities:\n" + activityText +
                "\n\nRecommend top 3 relevant activities.\n" +
                "Return ONLY valid JSON array like:\n" +
                "[{\"name\":\"...\",\"date\":\"...\",\"venue\":\"...\",\"reason\":\"...\"}]";

        Map<String, Object> body = Map.of(
                "contents", List.of(
                        Map.of("parts", List.of(
                                Map.of("text", prompt)
                        ))
                )
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.exchange(
                GEMINI_URL + "AIzaSyDlYQaCv__EMAAQJpJKQHzNDfppoDH50ho",   // ✅ FIXED
                HttpMethod.POST,
                request,
                Map.class
        );

        // 🔥 Extract response text
        Map resBody = response.getBody();
        List candidates = (List) resBody.get("candidates");
        Map first = (Map) candidates.get(0);
        Map content = (Map) first.get("content");
        List parts = (List) content.get("parts");
        Map textPart = (Map) parts.get(0);

        String result = textPart.get("text").toString();

        // 🔥 CLEAN JSON (important)
        result = result.replace("```json", "")
                       .replace("```", "")
                       .trim();

        return result;
    }
}