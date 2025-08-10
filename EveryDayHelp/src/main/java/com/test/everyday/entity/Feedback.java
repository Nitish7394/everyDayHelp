package com.test.everyday.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Feedback {

    @Id
    private String email;

    private String name;
    private String remarks;
    private int rating;  // 1 to 5
}
