package com.securities.operation.service;

import com.securities.operation.entity.Deal;
import com.securities.operation.repository.DealRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DealService {

    @Autowired
    private DealRepository dealRepository;

    public List<Deal> findAll() {
        return dealRepository.findAll();
    }

    public Deal findById(Long id) {
        return dealRepository.findById(id).orElse(null);
    }

    public Deal save(Deal deal) {
        return dealRepository.save(deal);
    }

    public void deleteById(Long id) {
        dealRepository.deleteById(id);
    }

    public List<Deal> findByTicker(String ticker) {
        return dealRepository.findByTicker(ticker);
    }
}