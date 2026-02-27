package org.ikigaidigital.application.usecase;

import org.ikigaidigital.domain.model.TimeDeposit;
import org.ikigaidigital.domain.port.TimeDepositRepositoryPort;
import org.ikigaidigital.domain.service.TimeDepositCalculator;

import java.util.List;

public class UpdateBalancesUseCase {

    private final TimeDepositRepositoryPort repository;
    private final TimeDepositCalculator calculator;

    public UpdateBalancesUseCase(TimeDepositRepositoryPort repository, TimeDepositCalculator calculator) {
        this.repository = repository;
        this.calculator = calculator;
    }

    public void execute() {
        List<TimeDeposit> deposits = repository.findAll();
        calculator.updateBalance(deposits);
        repository.saveAll(deposits);
    }
}