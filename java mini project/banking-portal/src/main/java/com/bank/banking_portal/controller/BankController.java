package com.bank.banking_portal.controller;

import java.math.BigDecimal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.bank.banking_portal.service.BankService;

@Controller
public class BankController {

    private final BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("accounts", bankService.getAllAccounts());
        return "index";
    }

    @PostMapping("/create")
    public String createAccount(@RequestParam String holderName,
                                @RequestParam BigDecimal initialBalance,
                                RedirectAttributes redirectAttributes) {
        try {
            bankService.createAccount(holderName, initialBalance);
            redirectAttributes.addFlashAttribute("success", "Account created for " + holderName + ".");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/deposit")
    public String deposit(@RequestParam Long accountId,
                          @RequestParam BigDecimal amount,
                          RedirectAttributes redirectAttributes) {
        try {
            bankService.deposit(accountId, amount);
            redirectAttributes.addFlashAttribute("success", "Deposited ₹" + amount + " into Account #" + accountId);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam Long accountId,
                           @RequestParam BigDecimal amount,
                           RedirectAttributes redirectAttributes) {
        try {
            bankService.withdraw(accountId, amount);
            redirectAttributes.addFlashAttribute("success", "Withdrew ₹" + amount + " from Account #" + accountId);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/transfer")
    public String transfer(@RequestParam Long fromAccountId,
                           @RequestParam Long toAccountId,
                           @RequestParam BigDecimal amount,
                           RedirectAttributes redirectAttributes) {
        try {
            bankService.transfer(fromAccountId, toAccountId, amount);
            redirectAttributes.addFlashAttribute("success",
                    "Transferred ₹" + amount + " from Account #" + fromAccountId + " to #" + toAccountId);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/";
    }
}