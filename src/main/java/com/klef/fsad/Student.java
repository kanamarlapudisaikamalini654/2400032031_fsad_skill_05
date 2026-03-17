package com.klef.fsad;

import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id;
    private String name;
    private String gender;
    private Certification certification; // injected via setter or @Autowired

    public Student() {
    }

    // Setters for AppConfig injection
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setGender(String gender) { this.gender = gender; }
    public void setCertification(Certification certification) { this.certification = certification; }

    // Display details
    public void displayDetails() {
        System.out.println("Student ID   : " + id);
        System.out.println("Student Name : " + name);
        System.out.println("Gender       : " + gender);
        System.out.println("Certification: " + certification);
        System.out.println("-----------------------------------");
    }
}