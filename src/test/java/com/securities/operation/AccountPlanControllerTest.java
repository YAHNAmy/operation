package com.securities.operation.controller;

import com.securities.operation.entity.AccountPlan;
import com.securities.operation.service.AccountPlanService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;  // ← ДОБАВИТЬ ЭТОТ ИМПОРТ
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountPlanController.class)
@WithMockUser  // ← ДОБАВИТЬ ЭТУ СТРОКУ
class AccountPlanControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccountPlanService accountPlanService;

    @Test
    void list_shouldReturnAccountPlanListPage() throws Exception {
        AccountPlan plan = new AccountPlan();
        plan.setId(1L);
        plan.setNumber("30101");
        plan.setName("счет клиентов");
        plan.setType("расчетный");

        List<AccountPlan> accountPlans = Arrays.asList(plan);
        when(accountPlanService.findAll()).thenReturn(accountPlans);

        mockMvc.perform(get("/account-plans"))
                .andExpect(status().isOk())
                .andExpect(view().name("account-plan-list"))
                .andExpect(model().attributeExists("accountPlans"));
    }

    @Test
    void createForm_shouldReturnFormPage() throws Exception {
        mockMvc.perform(get("/account-plans/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("account-plan-form"))
                .andExpect(model().attributeExists("accountPlan"));
    }
}