package com.mguatibonza.model;

import lombok.Getter;

import java.time.LocalDate;
import java.util.HashMap;

@Getter
public class TravelsManager {
    private HashMap<LocalDate, Travel> travels;

    public TravelsManager() {
        this.travels = new HashMap<>();
    }
}
