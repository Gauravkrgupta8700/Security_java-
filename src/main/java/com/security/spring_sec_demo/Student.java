package com.security.spring_sec_demo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@Data
public class Student {
    private int id;
    private String name;
    private String tech;


    public Student(){

    }

}
