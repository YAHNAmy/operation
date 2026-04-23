package com.securities.operation.service;

import com.securities.operation.entity.AccountPlan;
import com.securities.operation.repository.AccountPlanRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountPlanServiceTest {

    @Mock
    private AccountPlanRepository accountPlanRepository;

    @InjectMocks
    private AccountPlanService accountPlanService;

    private AccountPlan accountPlan;

    @BeforeEach
    void setUp() {
        accountPlan = new AccountPlan();
        accountPlan.setId(1L);
        accountPlan.setNumber("30101");
        accountPlan.setName("счет клиентов");
        accountPlan.setType("расчетный");
    }

    @Test
    void findAll_shouldReturnListOfAccountPlans() {
        List<AccountPlan> expected = Arrays.asList(accountPlan);
        when(accountPlanRepository.findAll()).thenReturn(expected);

        List<AccountPlan> result = accountPlanService.findAll();

        assertEquals(1, result.size());
        assertEquals("счет клиентов", result.get(0).getName());
        verify(accountPlanRepository, times(1)).findAll();
    }

    @Test
    void findById_shouldReturnAccountPlan_whenExists() {
        when(accountPlanRepository.findById(1L)).thenReturn(Optional.of(accountPlan));

        AccountPlan result = accountPlanService.findById(1L);

        assertNotNull(result);
        assertEquals("счет клиентов", result.getName());
    }

    @Test
    void findById_shouldReturnNull_whenNotExists() {
        when(accountPlanRepository.findById(99L)).thenReturn(Optional.empty());

        AccountPlan result = accountPlanService.findById(99L);

        assertNull(result);
    }

    @Test
    void save_shouldReturnSavedAccountPlan() {
        when(accountPlanRepository.save(accountPlan)).thenReturn(accountPlan);

        AccountPlan result = accountPlanService.save(accountPlan);

        assertNotNull(result);
        assertEquals("счет клиентов", result.getName());
    }

    @Test
    void deleteById_shouldCallRepositoryDelete() {
        doNothing().when(accountPlanRepository).deleteById(1L);

        accountPlanService.deleteById(1L);

        verify(accountPlanRepository, times(1)).deleteById(1L);
    }
}