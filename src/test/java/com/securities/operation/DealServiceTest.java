package com.securities.operation.service;

import com.securities.operation.entity.Deal;
import com.securities.operation.repository.DealRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DealServiceTest {

    @Mock
    private DealRepository dealRepository;

    @InjectMocks
    private DealService dealService;

    private Deal deal;

    @BeforeEach
    void setUp() {
        deal = new Deal();
        deal.setId(1L);
        deal.setAgreement("ДОГ-2023-001");
        deal.setTicker("SBER");
        deal.setQuantity(new BigDecimal("100"));
        deal.setPrice(new BigDecimal("250.50"));
        deal.setTotalCost(new BigDecimal("25050.00"));
        deal.setDate(LocalDateTime.now());
    }

    @Test
    void findAll_shouldReturnListOfDeals() {
        List<Deal> expected = Arrays.asList(deal);
        when(dealRepository.findAll()).thenReturn(expected);

        List<Deal> result = dealService.findAll();

        assertEquals(1, result.size());
        assertEquals("SBER", result.get(0).getTicker());
    }

    @Test
    void findById_shouldReturnDeal_whenExists() {
        when(dealRepository.findById(1L)).thenReturn(Optional.of(deal));

        Deal result = dealService.findById(1L);

        assertNotNull(result);
        assertEquals("SBER", result.getTicker());
    }

    @Test
    void save_shouldReturnSavedDeal() {
        when(dealRepository.save(deal)).thenReturn(deal);

        Deal result = dealService.save(deal);

        assertNotNull(result);
        assertEquals("SBER", result.getTicker());
    }

    @Test
    void deleteById_shouldCallRepositoryDelete() {
        doNothing().when(dealRepository).deleteById(1L);

        dealService.deleteById(1L);

        verify(dealRepository, times(1)).deleteById(1L);
    }
}