package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Trip {
    private Integer tripId;
    private Integer airportFromId;
    private Integer airportToId;
}
