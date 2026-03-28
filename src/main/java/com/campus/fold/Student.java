package com.campus.fold;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    private String rollNo;
    private String name;
    private String department;
    private String password;
    private String email;
    private String interest;

    public String getRollNo() {
        return rollNo;
    }
    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getInterest() {
        return interest;
    }
    public void setInterest(String interest) {
        this.interest = interest;
    }

    @Override
    public String toString() {
        return "Student [rollNo=" + rollNo + ", name=" + name + ", department=" + department +
               ", password=" + password + ", email=" + email + ", interest=" + interest + "]";
    }

    public Student(String rollNo, String name, String department, String interest, String email, String password) {
        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
        this.password = password;
        this.email = email;
        this.interest = interest;
    }

    public Student() {
    }
}
	