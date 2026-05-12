package com.sidehustle.consumer.dto;

import lombok.Data;

@Data
public class User {

    private Long id;

    private String first_name;

    private String last_name;

    private String email;

    private int age;

    // Parameterized constructor
    public User(Long id, String first_name, String last_name, String email, int age) {
        this.id = id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.email = email;
        this.age = age;
    }

    // Optionally, you can add a no-args constructor if needed for JPA
    public User() {
    }
}
