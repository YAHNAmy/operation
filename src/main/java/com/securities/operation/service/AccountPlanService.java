package com.securities.operation.service;

import com.securities.operation.entity.AccountPlan;
import com.securities.operation.repository.AccountPlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccountPlanService {

    @Autowired
    private AccountPlanRepository accountPlanRepository;

    public List<AccountPlan> findAll() {
        return accountPlanRepository.findAll();
    }

    public AccountPlan findById(Long id) {
        return accountPlanRepository.findById(id).orElse(null);
    }

    public AccountPlan save(AccountPlan accountPlan) {
        return accountPlanRepository.save(accountPlan);
    }

    public void deleteById(Long id) {
        accountPlanRepository.deleteById(id);
    }
}