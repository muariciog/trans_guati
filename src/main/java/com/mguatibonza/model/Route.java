package com.mguatibonza.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Route {
    private String departureCity;
    private String arrivalCity;
    private String company;
    private short kilometers;
    private short expensedGallons;
}
