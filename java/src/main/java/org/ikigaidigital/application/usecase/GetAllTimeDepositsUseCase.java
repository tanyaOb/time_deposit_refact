package org.ikigaidigital.application.usecase;

import org.ikigaidigital.domain.model.TimeDeposit;
import org.ikigaidigital.domain.port.TimeDepositRepositoryPort;

import java.util.List;

public class GetAllTimeDepositsUseCase {

    private final TimeDepositRepositoryPort repository;

    public GetAllTimeDepositsUseCase(TimeDepositRepositoryPort repository) {
        this.repository = repository;
    }

    public List<TimeDeposit> execute() {
        return repository.findAll();
    }
}
