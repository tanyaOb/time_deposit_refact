package org.ikigaidigital.adapter.in.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.ikigaidigital.application.usecase.GetAllTimeDepositsUseCase;
import org.ikigaidigital.application.usecase.UpdateBalancesUseCase;
import org.ikigaidigital.domain.model.TimeDeposit;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/time-deposits")
@Tag(name = "Time Deposits", description = "API for working with temporary deposits")
public class TimeDepositController {

    private final GetAllTimeDepositsUseCase getAllUseCase;
    private final UpdateBalancesUseCase updateBalancesUseCase;

    public TimeDepositController(GetAllTimeDepositsUseCase getAllUseCase,
                                 UpdateBalancesUseCase updateBalancesUseCase) {
        this.getAllUseCase = getAllUseCase;
        this.updateBalancesUseCase = updateBalancesUseCase;
    }

    @GetMapping
    @Operation(summary = "Get all temporary deposits")
    public List<TimeDeposit> getAll() {
        return getAllUseCase.execute();
    }

    @PostMapping("/update-balances")
    @Operation(summary = "Update balances of all deposits")
    public void updateBalances() {
        updateBalancesUseCase.execute();
    }
}
