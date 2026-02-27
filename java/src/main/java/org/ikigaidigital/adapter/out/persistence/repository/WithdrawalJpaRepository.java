package org.ikigaidigital.adapter.out.persistence.repository;

import org.ikigaidigital.adapter.out.persistence.entity.WithdrawalJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WithdrawalJpaRepository  extends JpaRepository<WithdrawalJpaEntity, Integer> {
}
