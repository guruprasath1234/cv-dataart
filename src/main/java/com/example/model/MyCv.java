package com.example.model;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MyCv {
    private String name;
    private Integer age;
    private String address;
    private String email;
    private String phone;
    private List<String> skills;
    private String education;
    private String experience;
    private String githubProfile;
}
