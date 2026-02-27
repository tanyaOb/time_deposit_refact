package org.ikigaidigital;


import org.ikigaidigital.adapter.in.web.TimeDepositController;
import org.ikigaidigital.adapter.out.persistence.entity.TimeDepositJpaEntity;
import org.ikigaidigital.adapter.out.persistence.repository.TimeDepositJpaRepository;
import org.ikigaidigital.domain.model.TimeDeposit;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.TestPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class TimeDepositServiceIntegrationTest {

    @Container
    public static PostgreSQLContainer<?> postgresContainer = new PostgreSQLContainer<>("postgres:15")
            .withPassword("postgres");

    @Autowired
    private TimeDepositJpaRepository timeDepositRepository;

    @Autowired
    private TimeDepositController timeDepositService;

    @DynamicPropertySource
    static void configureProperties(org.springframework.test.context.DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", () -> "jdbc:tc:postgresql:15:///testdb");
        registry.add("spring.datasource.username", postgresContainer::getUsername);
        registry.add("spring.datasource.password", postgresContainer::getPassword);
    }

    @BeforeEach
    void setUp() {
        TimeDeposit timeDeposit1 = new TimeDeposit(1, "Basic", 10000.00, 60);
        TimeDepositJpaEntity deposit1 = new TimeDepositJpaEntity(timeDeposit1);
        TimeDeposit timeDeposit2 = new TimeDeposit(2, "Student", 10000.00, 90);
        TimeDepositJpaEntity deposit2 = new TimeDepositJpaEntity(timeDeposit2);

        timeDepositRepository.saveAll(List.of(deposit1, deposit2));
    }

    @AfterEach
    void tearDown() {
        timeDepositRepository.deleteAll();
    }

    @Test
    void testUpdateBalances() {
        timeDepositService.updateBalances();

        List<TimeDepositJpaEntity> deposits = timeDepositRepository.findAll();
        assertThat(deposits).hasSize(2);

        TimeDeposit deposit1 = deposits.get(0).toDomain();
        TimeDeposit deposit2 = deposits.get(1).toDomain();

        assertThat(deposit1.getBalance()).isEqualByComparingTo(1010d);
        assertThat(deposit2.getBalance()).isEqualByComparingTo(2060d);
    }
}
