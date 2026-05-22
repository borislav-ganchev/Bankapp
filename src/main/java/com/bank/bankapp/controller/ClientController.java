package com.bank.bankapp.controller;

import com.bank.bankapp.entity.Client;
import com.bank.bankapp.entity.ClientType;
import com.bank.bankapp.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping("/clients/new")
    public String showForm(Model model) {
        model.addAttribute("client", new Client());
        return "client-form";
    }

    @GetMapping("/clients")
    public String listClients(Model model) {
        model.addAttribute("clients", clientService.getAllClients());
        return "clients";
    }

    @PostMapping("/clients/save")
    public String saveClient(@Valid @ModelAttribute Client client,
                             BindingResult result,
                             Model model) {

        // Bean validation errors
        if (result.hasErrors()) {
            return "client-form";
        }

        try {
            clientService.saveClient(client);
        } catch (IllegalArgumentException e) {

            // INDIVIDUAL errors
            if (e.getMessage().contains("EGN")) {
                result.rejectValue("egn", "error.egn", e.getMessage());
            }

            if (e.getMessage().contains("First and last")) {
                result.rejectValue("firstName", "error.firstName", e.getMessage());
            }

            // COMPANY errors
            if (e.getMessage().contains("Company")) {
                result.rejectValue("companyName", "error.companyName", e.getMessage());
            }

            if (e.getMessage().contains("Owner")) {

                result.rejectValue("ownerFirstName", "error.ownerFirstName", e.getMessage());

                result.rejectValue("ownerLastName", "error.ownerLastName", e.getMessage());
            }

            if (e.getMessage().contains("EIK")) {
                result.rejectValue("eik", "error.eik", e.getMessage());
            }

            return "client-form";
        }

        return "redirect:/clients";
    }
}