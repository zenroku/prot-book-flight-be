package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Payment {
    private Integer paymentId;
    private String paymentMethod;
    private Double payTotal;
}
