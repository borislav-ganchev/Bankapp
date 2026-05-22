package com.bank.bankapp.service;

import com.bank.bankapp.entity.BankAccount;
import com.bank.bankapp.entity.Client;
import com.bank.bankapp.repository.BankAccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BankAccountService {

    private final BankAccountRepository bankAccountRepository;
    private final ClientService clientService;

    public BankAccountService(BankAccountRepository bankAccountRepository,
                              ClientService clientService) {
        this.bankAccountRepository = bankAccountRepository;
        this.clientService = clientService;
    }

    // CREATE ACCOUNT
    public BankAccount createAccount(BankAccount account) {

        // resolve client from clientId (coming from form)
        Client client = clientService.getClientById(account.getClientId());

        account.setClient(client);

        return bankAccountRepository.save(account);
    }

    // GET ALL ACCOUNTS
    public List<BankAccount> getAllAccounts() {
        return bankAccountRepository.findAll();
    }

    // GET ACCOUNT BY IBAN
    public BankAccount getAccountByIban(String iban) {
        return bankAccountRepository.findById(iban)
                .orElseThrow(() -> new RuntimeException("Account not found: " + iban));
    }

    // DELETE ACCOUNT
    public void deleteAccount(String iban) {
        bankAccountRepository.deleteById(iban);
    }
}