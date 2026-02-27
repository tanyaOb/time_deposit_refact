package org.ikigaidigital.adapter.out.persistence.repository;

import org.ikigaidigital.adapter.out.persistence.entity.TimeDepositJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TimeDepositJpaRepository extends JpaRepository<TimeDepositJpaEntity, Integer> {
}
