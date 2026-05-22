package com.bank.bankapp.service;

import com.bank.bankapp.entity.Credit;
import com.bank.bankapp.entity.CreditType;
import com.bank.bankapp.repository.CreditRepository;
import org.springframework.stereotype.Service;
import com.bank.bankapp.dto.RepaymentRow;
import java.util.ArrayList;
import java.util.List;

import java.util.List;

@Service
public class CreditService {

    private final CreditRepository creditRepository;

    public CreditService(CreditRepository creditRepository) {
        this.creditRepository = creditRepository;
    }

    // SAVE CREDIT (business rules here later expanded)
    public Credit createCredit(Credit credit) {

        // BASIC BUSINESS RULES (STEP 1 version)

        if (credit.getType() == CreditType.CONSUMER) {

            // interest rate = 10% (we store logic conceptually now)
            if (credit.getAmount() == null || credit.getAmount() <= 0) {
                throw new IllegalArgumentException("Amount must be > 0");
            }

        } else if (credit.getType() == CreditType.MORTGAGE) {

            // interest rate = 5%
            if (credit.getAmount() == null || credit.getAmount() <= 0) {
                throw new IllegalArgumentException("Amount must be > 0");
            }
        }

        return creditRepository.save(credit);
    }

    public List<Credit> getAllCredits() {
        return creditRepository.findAll();
    }

    public Credit getById(Long id) {
        return creditRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Credit not found"));
    }

    public List<RepaymentRow> calculateSchedule(Credit credit) {

        double principal = credit.getAmount();

        double annualRate = switch (credit.getType()) {
            case CONSUMER -> 0.10;   // 10%
            case MORTGAGE -> 0.05;   // 5%
        };

        double monthlyRate = annualRate / 12.0;
        int months = credit.getTermMonths();

        // Annuity formula
        double payment = (principal * monthlyRate * Math.pow(1 + monthlyRate, months))
                / (Math.pow(1 + monthlyRate, months) - 1);

        List<RepaymentRow> schedule = new ArrayList<>();

        double remaining = principal;

        for (int i = 1; i <= months; i++) {

            double interest = remaining * monthlyRate;
            double principalPart = payment - interest;
            remaining -= principalPart;

            if (remaining < 0) remaining = 0;

            schedule.add(new RepaymentRow(
                    i,
                    round(payment),
                    round(interest),
                    round(principalPart),
                    round(remaining)
            ));
        }

        return schedule;
    }

    // helper
    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}