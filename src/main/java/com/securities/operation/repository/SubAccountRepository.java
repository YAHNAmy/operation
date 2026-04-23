package com.securities.operation.repository;

import com.securities.operation.entity.SubAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SubAccountRepository extends JpaRepository<SubAccount, Long> {
    List<SubAccount> findByAccountPlanId(Long accountPlanId);
}