/*
package com.securities.operation.controller;

import com.securities.operation.entity.AccountPlan;
import com.securities.operation.service.AccountPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/account-plans")
public class AccountPlanController {

    @Autowired
    private AccountPlanService accountPlanService;

    @GetMapping
    public String list(Model model) {
        List<AccountPlan> accountPlans = accountPlanService.findAll();

        // DEBUG вывод
        System.out.println("=====================================");
        System.out.println("Найдено записей: " + accountPlans.size());
        for (AccountPlan plan : accountPlans) {
            System.out.println(" - " + plan.getName());
        }
        System.out.println("=====================================");

        model.addAttribute("accountPlans", accountPlans);
        return "account-plan-list";
    }

    // Показать форму для создания новой записи
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("accountPlan", new AccountPlan());
        return "account-plan-form";
    }

    // Сохранить новую запись
    @PostMapping
    public String save(@ModelAttribute AccountPlan accountPlan) {
        accountPlanService.save(accountPlan);
        return "redirect:/account-plans";
    }

    // Показать форму для редактирования
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        AccountPlan accountPlan = accountPlanService.findById(id);
        model.addAttribute("accountPlan", accountPlan);
        return "account-plan-form";
    }

    // Удалить запись
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        accountPlanService.deleteById(id);
        return "redirect:/account-plans";
    }
} */




package com.securities.operation.controller;

import com.securities.operation.entity.AccountPlan;
import com.securities.operation.service.AccountPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/account-plans")
public class AccountPlanController {

    @Autowired
    private AccountPlanService accountPlanService;

    // Список
    @GetMapping
    public String list(Model model) {
        List<AccountPlan> accountPlans = accountPlanService.findAll();
        model.addAttribute("accountPlans", accountPlans);
        return "account-plan-list";
    }

    // Форма добавления
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("accountPlan", new AccountPlan());
        return "account-plan-form";
    }

    // Сохранение
    @PostMapping("/save")
    public String save(@ModelAttribute AccountPlan accountPlan) {
        accountPlanService.save(accountPlan);
        return "redirect:/account-plans";
    }

    // Форма редактирования
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        AccountPlan accountPlan = accountPlanService.findById(id);
        model.addAttribute("accountPlan", accountPlan);
        return "account-plan-form";
    }

    // Удаление
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        accountPlanService.deleteById(id);
        return "redirect:/account-plans";
    }
}