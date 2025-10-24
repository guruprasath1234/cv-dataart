package com.example.test;

import com.example.model.MyCv;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

public class MyCvTest {

    private MyCv cv;

    @BeforeMethod
    public void setUp() {
        // Build the CV — this runs before each test
        cv = MyCv.builder()
                .name("Guruprasath M")
                .age(21)
                .address(" Dinnur , Hosur , Tamil Nadu, India")
                .email("guruprasathm@gmail.com")
                .phone("+91-7550122892")
                .skills(Arrays.asList("Java", "Spring Boot", "NestJS", "React", "MySQL"))
                .education("B.E. in Computer Science ")
                .experience("Intern - Frontend Developer ")
                .githubProfile("https://github.com/guruprasath1234")
                .build();
    }

    @Test
    public void printCvBeautified() {
        System.out.println("\n========= My CV =========");
        System.out.println("Name: " + cv.getName());
        System.out.println("Age: " + cv.getAge());
        System.out.println("Address: " + cv.getAddress());
        System.out.println("Email: " + cv.getEmail());
        System.out.println("Phone: " + cv.getPhone());
        System.out.println("Education: " + cv.getEducation());
        System.out.println("Experience: " + cv.getExperience());
        System.out.println("Skills: " + String.join(", ", cv.getSkills()));
        System.out.println("GitHub: " + cv.getGithubProfile());
        System.out.println("==========================\n");
    }

    @AfterMethod
    public void validateFields() {
        // AssertJ validations for required fields
        assertThat(cv).isNotNull();
        assertThat(cv.getName()).as("Name should not be blank").isNotBlank();
        assertThat(cv.getAge()).as("Age should be positive").isNotNull().isGreaterThan(0);
        assertThat(cv.getAddress()).as("Address should not be blank").isNotBlank();
        assertThat(cv.getEmail()).as("Email should contain @").contains("@");
        assertThat(cv.getPhone()).as("Phone should not be blank").isNotBlank();
        assertThat(cv.getSkills()).as("Skills list should not be empty").isNotEmpty();
        assertThat(cv.getEducation()).as("Education should be filled").isNotBlank();
        assertThat(cv.getExperience()).as("Experience should be filled").isNotBlank();
        assertThat(cv.getGithubProfile()).as("GitHub profile should contain https").contains("https://");
    }
}
