package org.ikigaidigital.domain.port;

import org.ikigaidigital.domain.model.TimeDeposit;

import java.util.List;

public interface TimeDepositRepositoryPort {

    void saveAll(List<TimeDeposit> deposits);
    List<TimeDeposit> findAll();
}
