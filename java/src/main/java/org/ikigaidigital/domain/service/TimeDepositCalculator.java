package org.ikigaidigital.domain.service;

import org.ikigaidigital.domain.model.TimeDeposit;
import org.ikigaidigital.domain.service.interest.BasicInterest;
import org.ikigaidigital.domain.service.interest.Interest;
import org.ikigaidigital.domain.service.interest.PremiumInterest;
import org.ikigaidigital.domain.service.interest.StudentInterest;

import java.util.List;

public class TimeDepositCalculator {

    public void updateBalance(List<TimeDeposit> deposits) {
        for (TimeDeposit deposit : deposits) {
            Interest interestStrategy = selectStrategy(deposit);
            double interest = interestStrategy.calculate(deposit);
            deposit.setBalance(deposit.getBalance() + interest);
        }
    }

    private Interest selectStrategy(TimeDeposit deposit) {
        return switch (deposit.getPlanType().toLowerCase()) {
            case "student" -> new StudentInterest();
            case "premium" -> new PremiumInterest();
            default -> new BasicInterest();
        };
    }
}
