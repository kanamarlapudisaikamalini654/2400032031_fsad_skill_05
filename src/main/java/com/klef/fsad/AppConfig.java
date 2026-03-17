package com.klef.fsad;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.klef.fsad")
public class AppConfig {

    // Define two Student beans with different details
    @Bean(name = "student1")
    public Student student1(Certification certification) {
        Student s = new Student();
        s.setId(1);
        s.setName("Kamalini");
        s.setGender("Female");
        s.setCertification(certification); // inject Certification
        return s;
    }

    @Bean(name = "student2")
    public Student student2(Certification certification) {
        Student s = new Student();
        s.setId(2);
        s.setName("Praneetha");
        s.setGender("Female");
        s.setCertification(certification);
        return s;
    }
}