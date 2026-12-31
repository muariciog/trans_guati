package com.mguatibonza.model;

import lombok.Getter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

@Getter
public class TravelsManager {
    private HashMap<LocalDate, Travel> travels;
    private ArrayList<Route> routes;
}
