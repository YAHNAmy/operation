package com.securities.operation.service;

import com.securities.operation.entity.Operation;
import com.securities.operation.repository.OperationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OperationService {

    @Autowired
    private OperationRepository operationRepository;

    public List<Operation> findAll() {
        return operationRepository.findAll();
    }

    public Operation findById(Long id) {
        return operationRepository.findById(id).orElse(null);
    }

    public Operation save(Operation operation) {
        return operationRepository.save(operation);
    }

    public void deleteById(Long id) {
        operationRepository.deleteById(id);
    }

    public List<Operation> findByDealId(Long dealId) {
        return operationRepository.findByDealId(dealId);
    }

    public List<Operation> findBySubAccountId(Long subAccountId) {
        return operationRepository.findBySubAccountId(subAccountId);
    }
}


