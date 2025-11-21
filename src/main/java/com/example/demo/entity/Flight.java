package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Flight {
    private Integer flightId;
    private Integer seatId;
    private String name;
    private LocalDateTime timeFrom;
    private LocalDateTime timeTo;
    private Double price;
}
