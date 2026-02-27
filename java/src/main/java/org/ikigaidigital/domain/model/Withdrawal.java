package org.ikigaidigital.domain.model;

import java.time.LocalDate;

public class Withdrawal {

    private int id;
    private int timeDepositId;
    private double amount;
    private LocalDate date;

    public Withdrawal(int id, int timeDepositId, double amount, LocalDate date) {
        this.id = id;
        this.timeDepositId = timeDepositId;
        this.amount = amount;
        this.date = date;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public int getTimeDepositId() {
        return timeDepositId;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

}
