package com.mguatibonza.model;

import com.mguatibonza.net.ApiUtils;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Route {
    private String departureCity;
    private String arrivalCity;
    private String company;
    private short kilometers;
    private short expensedGallons;

    @Builder
    public Route(String departureCity, String arrivalCity, String company, short expensedGallons) {
        this.departureCity = departureCity;
        this.arrivalCity = arrivalCity;
        this.company = company;
        this.expensedGallons = expensedGallons;
        this.kilometers = ApiUtils.getKilometers(departureCity, arrivalCity);
    }
}
