package com.test.everyday.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
public class AdminNotice {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Integer notice_id;
   private String title;
   private String Description;
   
   
}
