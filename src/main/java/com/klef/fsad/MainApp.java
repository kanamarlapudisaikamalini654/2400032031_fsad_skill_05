package com.klef.fsad;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Retrieve both student beans
        Student student1 = (Student) context.getBean("student1");
        Student student2 = (Student) context.getBean("student2");

        // Display details
        student1.displayDetails();
        student2.displayDetails();
    }
}