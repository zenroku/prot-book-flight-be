package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Book {
    private Integer bookId;
    // normally we can use OneToMany and ManyToOne object to maintain easy relation between object, but for simplicity just follow the ERD
    private Integer flightId;
    private Integer userId;
    private Integer paymentId;
    private String status;
}
