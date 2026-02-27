package org.ikigaidigital.domain.service.interest;

import org.ikigaidigital.domain.model.TimeDeposit;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PremiumInterest implements Interest {
    @Override
    public double calculate(TimeDeposit deposit) {
        if (deposit.getDays() <= 45) return 0;
        double interest = deposit.getBalance() * 0.05 / 12;
        return new BigDecimal(interest).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
