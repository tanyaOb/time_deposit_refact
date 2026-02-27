package org.ikigaidigital.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ikigaidigital.domain.model.Withdrawal;

import java.time.LocalDate;

@Entity
@Table(name = "withdrawals")
@Getter
@Setter
@NoArgsConstructor
public class WithdrawalJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer timeDepositId;
    private Double amount;
    private LocalDate date;


    public WithdrawalJpaEntity(Withdrawal withdrawal) {
        this.id = withdrawal.getId();
        this.timeDepositId = withdrawal.getTimeDepositId();
        this.amount = withdrawal.getAmount();
        this.date = withdrawal.getDate();
    }

    public Withdrawal toDomain() {
        return new Withdrawal(id, timeDepositId, amount, date);
    }

}
