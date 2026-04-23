package com.securities.operation.repository;

import com.securities.operation.entity.Deal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface DealRepository extends JpaRepository<Deal, Long> {
    List<Deal> findByTicker(String ticker);
    List<Deal> findByDateBetween(LocalDateTime start, LocalDateTime end);
}