package com.bank.bankapp.dto;

public class RepaymentRow {

    private int month;
    private double payment;
    private double interest;
    private double principal;
    private double remainingBalance;

    public RepaymentRow(int month, double payment, double interest, double principal, double remainingBalance) {
        this.month = month;
        this.payment = payment;
        this.interest = interest;
        this.principal = principal;
        this.remainingBalance = remainingBalance;
    }

    public int getMonth() {
        return month;
    }

    public double getPayment() {
        return payment;
    }

    public double getInterest() {
        return interest;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getRemainingBalance() {
        return remainingBalance;
    }
}