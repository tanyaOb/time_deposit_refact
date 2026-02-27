package org.ikigaidigital.adapter.out.persistence.adapter;

import org.ikigaidigital.adapter.out.persistence.entity.TimeDepositJpaEntity;
import org.ikigaidigital.adapter.out.persistence.repository.TimeDepositJpaRepository;
import org.ikigaidigital.domain.model.TimeDeposit;
import org.ikigaidigital.domain.port.TimeDepositRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class TimeDepositRepositoryAdapter implements TimeDepositRepositoryPort {

    private final TimeDepositJpaRepository repository;

    public TimeDepositRepositoryAdapter(TimeDepositJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<TimeDeposit> findAll() {
        return repository.findAll().stream()
                .map(TimeDepositJpaEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void saveAll(List<TimeDeposit> deposits) {
        List<TimeDepositJpaEntity> entities = deposits.stream()
                .map(TimeDepositJpaEntity::new)
                .collect(Collectors.toList());
        repository.saveAll(entities);
    }
}
