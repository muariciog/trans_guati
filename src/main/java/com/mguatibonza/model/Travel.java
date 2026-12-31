package com.mguatibonza.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
public class Travel {
    private final String id;
    private Route route;
    private LocalDate dateOfDeparture;
    private short chargedTons;
    private int tonValue;
    private int totalTravelIncome;
    private int totalTravelDiscounted;
    private int companyAdvance;
    private int advanceDelivered;
    private int travelExpenses;
    private int travelBalance;
    private int incomeOutcome;
    private int companyRealPay;
    private int travelTotal;
    private Note travelNote;

    @Builder
    public Travel(Route route, LocalDate dateOfDeparture, short chargedTons, int tonValue,
                  int companyAdvance, int advanceDelivered, int travelExpenses, int companyRealPay, Note travelNote) {
        this.id = UUID.randomUUID().toString();
        this.route = route;
        this.dateOfDeparture = dateOfDeparture;
        this.chargedTons = chargedTons;
        this.tonValue = tonValue;
        this.companyAdvance = companyAdvance;
        this.advanceDelivered = advanceDelivered;
        this.travelExpenses = travelExpenses;
        this.companyRealPay = companyRealPay;
        this.travelNote = travelNote;
        travelCalculator();
    }

    public void travelCalculator() {
        this.totalTravelIncome = this.chargedTons * this.tonValue;
        this.totalTravelDiscounted = this.totalTravelIncome - (int)(this.totalTravelIncome*0.016);
        this.travelBalance = this.totalTravelDiscounted - this.companyAdvance;
        this.incomeOutcome = this.totalTravelDiscounted - this.travelExpenses;
        this.travelTotal = this.companyAdvance - this.companyRealPay;
    }

}
