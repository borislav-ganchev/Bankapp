package com.bank.bankapp.controller;

import com.bank.bankapp.entity.BankAccount;
import com.bank.bankapp.entity.AccountStatus;
import com.bank.bankapp.entity.Client;
import com.bank.bankapp.service.BankAccountService;
import com.bank.bankapp.service.ClientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/accounts")
public class BankAccountController {

    private final BankAccountService bankAccountService;
    private final ClientService clientService;

    public BankAccountController(BankAccountService bankAccountService,
                                 ClientService clientService) {
        this.bankAccountService = bankAccountService;
        this.clientService = clientService;
    }

    // SHOW FORM
    @GetMapping("/new")
    public String showForm(Model model) {

        model.addAttribute("account", new BankAccount());
        model.addAttribute("clients", clientService.getAllClients());
        model.addAttribute("statuses", AccountStatus.values());

        return "account-form";
    }

    // SAVE ACCOUNT
    @PostMapping("/save")
    public String saveAccount(@Valid @ModelAttribute("account") BankAccount account,
                              BindingResult result,
                              Model model) {

        // MANUAL validation for dropdown
        if (account.getClientId() == null) {
            result.rejectValue("clientId", "error.clientId", "Client must be selected");
        }

        if (result.hasErrors()) {
            model.addAttribute("account", account);
            model.addAttribute("clients", clientService.getAllClients());
            model.addAttribute("statuses", AccountStatus.values());
            return "account-form";
        }

        bankAccountService.createAccount(account);
        return "redirect:/accounts";
    }

    // LIST ACCOUNTS
    @GetMapping
    public String listAccounts(Model model) {

        model.addAttribute("accounts", bankAccountService.getAllAccounts());

        return "accounts";
    }
}