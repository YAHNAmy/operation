package com.securities.operation.controller;

import com.securities.operation.entity.Deal;
import com.securities.operation.service.DealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/deals")
public class DealController {

    @Autowired
    private DealService dealService;

    @GetMapping
    public String list(Model model) {
        List<Deal> deals = dealService.findAll();
        model.addAttribute("deals", deals);
        return "deal-list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("deal", new Deal());
        return "deal-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Deal deal) {
        // Вычисляем общую сумму = количество * цена
        if (deal.getQuantity() != null && deal.getPrice() != null) {
            deal.setTotalCost(deal.getQuantity().multiply(deal.getPrice()));
        }

        dealService.save(deal);
        return "redirect:/deals";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Deal deal = dealService.findById(id);
        model.addAttribute("deal", deal);
        return "deal-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        dealService.deleteById(id);
        return "redirect:/deals";
    }
}