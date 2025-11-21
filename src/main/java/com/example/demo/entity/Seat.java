package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Seat {
    private Integer seatId;
    private Integer tripId;
    private Integer planeId;
    private String seatType;
    private Integer seatTotal;
}
