/*package com.securities.operation.controller;

import com.securities.operation.entity.Operation;
import com.securities.operation.service.OperationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/operations")
public class OperationController {

    @Autowired
    private OperationService operationService;

    @GetMapping
    public String list(Model model) {
        List<Operation> operations = operationService.findAll();
        System.out.println("=== ОПЕРАЦИИ ===");
        System.out.println("Найдено операций: " + operations.size());
        model.addAttribute("operations", operations);
        return "operation-list";
    }
}

 */


        package com.securities.operation.controller;

import com.securities.operation.entity.Deal;
import com.securities.operation.entity.Operation;
import com.securities.operation.entity.SubAccount;
import com.securities.operation.service.DealService;
import com.securities.operation.service.OperationService;
import com.securities.operation.service.SubAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/operations")
public class OperationController {

    @Autowired
    private OperationService operationService;

    @Autowired
    private DealService dealService;

    @Autowired
    private SubAccountService subAccountService;

    @GetMapping
    public String list(Model model) {
        List<Operation> operations = operationService.findAll();
        model.addAttribute("operations", operations);
        return "operation-list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("operation", new Operation());
        model.addAttribute("deals", dealService.findAll());
        model.addAttribute("subAccounts", subAccountService.findAll());
        return "operation-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Operation operation) {
        operationService.save(operation);
        return "redirect:/operations";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Operation operation = operationService.findById(id);
        model.addAttribute("operation", operation);
        model.addAttribute("deals", dealService.findAll());
        model.addAttribute("subAccounts", subAccountService.findAll());
        return "operation-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        operationService.deleteById(id);
        return "redirect:/operations";
    }
}
