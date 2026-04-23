/*package com.securities.operation.controller;

import com.securities.operation.entity.SubAccount;
import com.securities.operation.service.SubAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/sub-accounts")
public class SubAccountController {

    @Autowired
    private SubAccountService subAccountService;

    @GetMapping
    public String list(Model model) {
        List<SubAccount> subAccounts = subAccountService.findAll();
        model.addAttribute("subAccounts", subAccounts);
        return "sub-account-list";
    }
}
        */


        package com.securities.operation.controller;

import com.securities.operation.entity.AccountPlan;
import com.securities.operation.entity.SubAccount;
import com.securities.operation.service.AccountPlanService;
import com.securities.operation.service.SubAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/sub-accounts")
public class SubAccountController {

    @Autowired
    private SubAccountService subAccountService;

    @Autowired
    private AccountPlanService accountPlanService;

    @GetMapping
    public String list(Model model) {
        List<SubAccount> subAccounts = subAccountService.findAll();
        model.addAttribute("subAccounts", subAccounts);
        return "sub-account-list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("subAccount", new SubAccount());
        List<AccountPlan> accountPlans = accountPlanService.findAll();
        model.addAttribute("accountPlans", accountPlans);
        return "sub-account-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute SubAccount subAccount) {
        subAccountService.save(subAccount);
        return "redirect:/sub-accounts";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        SubAccount subAccount = subAccountService.findById(id);
        model.addAttribute("subAccount", subAccount);
        List<AccountPlan> accountPlans = accountPlanService.findAll();
        model.addAttribute("accountPlans", accountPlans);
        return "sub-account-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        subAccountService.deleteById(id);
        return "redirect:/sub-accounts";
    }
}