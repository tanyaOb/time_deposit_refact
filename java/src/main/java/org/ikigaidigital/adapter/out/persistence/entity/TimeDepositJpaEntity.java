package org.ikigaidigital.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ikigaidigital.domain.model.TimeDeposit;

@Entity
@Table(name = "time_deposits")
@Getter
@Setter
@NoArgsConstructor
public class TimeDepositJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String planType;
    private Double balance;
    private Integer days;


    public TimeDepositJpaEntity(TimeDeposit deposit) {
        this.id = deposit.getId();
        this.planType = deposit.getPlanType();
        this.balance = deposit.getBalance();
        this.days = deposit.getDays();
    }

    public TimeDeposit toDomain() {
        return new TimeDeposit(id, planType, balance, days);
    }

}
