package org.ikigaidigital.adapter.out.persistence.adapter;

import org.ikigaidigital.adapter.out.persistence.entity.WithdrawalJpaEntity;
import org.ikigaidigital.adapter.out.persistence.repository.WithdrawalJpaRepository;
import org.ikigaidigital.domain.model.Withdrawal;
import org.ikigaidigital.domain.port.WithdrawalRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class WithdrawalRepositoryAdapter implements WithdrawalRepositoryPort {

    private final WithdrawalJpaRepository repository;

    public WithdrawalRepositoryAdapter(WithdrawalJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Withdrawal> findAll() {
        return repository.findAll().stream()
                .map(WithdrawalJpaEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void saveAll(List<Withdrawal> withdrawals) {
        List<WithdrawalJpaEntity> entities = withdrawals.stream()
                .map(WithdrawalJpaEntity::new)
                .collect(Collectors.toList());
        repository.saveAll(entities);
    }
}
