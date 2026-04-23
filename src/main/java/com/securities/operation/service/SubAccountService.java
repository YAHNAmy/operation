package com.securities.operation.service;

import com.securities.operation.entity.SubAccount;
import com.securities.operation.repository.SubAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubAccountService {

    @Autowired
    private SubAccountRepository subAccountRepository;

    public List<SubAccount> findAll() {
        return subAccountRepository.findAll();
    }

    public SubAccount findById(Long id) {
        return subAccountRepository.findById(id).orElse(null);
    }

    public SubAccount save(SubAccount subAccount) {
        return subAccountRepository.save(subAccount);
    }

    public void deleteById(Long id) {
        subAccountRepository.deleteById(id);
    }

    public List<SubAccount> findByAccountPlanId(Long accountPlanId) {
        return subAccountRepository.findByAccountPlanId(accountPlanId);
    }
}