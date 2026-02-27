package org.ikigaidigital.domain.port;

import org.ikigaidigital.domain.model.Withdrawal;

import java.util.List;

public interface WithdrawalRepositoryPort {

    void saveAll(List<Withdrawal> deposits);
    List<Withdrawal> findAll();

}
