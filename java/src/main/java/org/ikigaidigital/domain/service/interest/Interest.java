package org.ikigaidigital.domain.service.interest;


import org.ikigaidigital.domain.model.TimeDeposit;

public interface Interest {
    double calculate(TimeDeposit deposit);
}
