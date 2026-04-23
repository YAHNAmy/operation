package com.securities.operation.repository;

import com.securities.operation.entity.AccountPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountPlanRepository extends JpaRepository<AccountPlan, Long> {
    // Дополнительные методы можно добавить позже
}