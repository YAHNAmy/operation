package com.securities.operation.repository;

import com.securities.operation.entity.Operation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface OperationRepository extends JpaRepository<Operation, Long> {
    List<Operation> findByDealId(Long dealId);
    List<Operation> findBySubAccountId(Long subAccountId);
    List<Operation> findByDate(LocalDate date);
    List<Operation> findByType(String type);
}