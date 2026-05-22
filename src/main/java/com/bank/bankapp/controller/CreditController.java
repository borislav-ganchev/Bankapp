package com.bank.bankapp.controller;

import com.bank.bankapp.entity.Credit;
import com.bank.bankapp.entity.CreditType;
import com.bank.bankapp.service.ClientService;
import com.bank.bankapp.service.CreditService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import com.bank.bankapp.entity.Client;

@Controller
@RequestMapping("/credits")
public class CreditController {

    private final CreditService creditService;
    private final ClientService clientService;

    public CreditController(CreditService creditService,
                            ClientService clientService) {
        this.creditService = creditService;
        this.clientService = clientService;
    }

    // SHOW FORM
    @GetMapping("/new")
    public String showForm(Model model) {

        model.addAttribute("credit", new Credit());
        model.addAttribute("clients", clientService.getAllClients());
        model.addAttribute("types", CreditType.values());

        return "credit-form";
    }

    // SAVE CREDIT
    @PostMapping("/save")
    public String saveCredit(@Valid @ModelAttribute("credit") Credit credit,
                             BindingResult result,
                             Model model) {

        if (credit.getClientId() == null) {
            result.rejectValue("clientId", "error.clientId", "Client is required");
        }

        if (result.hasErrors()) {
            model.addAttribute("clients", clientService.getAllClients());
            model.addAttribute("types", CreditType.values());
            return "credit-form";
        }

        Client client = clientService.getById(credit.getClientId());
        credit.setClient(client);

        creditService.createCredit(credit);

        return "redirect:/credits";
    }

    // LIST CREDITS
    @GetMapping
    public String listCredits(Model model) {

        model.addAttribute("credits", creditService.getAllCredits());

        return "credits";
    }

    @GetMapping("/{id}/schedule")
    public String showSchedule(@PathVariable Long id, Model model) {

        Credit credit = creditService.getById(id);

        model.addAttribute("credit", credit);
        model.addAttribute("schedule", creditService.calculateSchedule(credit));

        return "credit-schedule";
    }
}