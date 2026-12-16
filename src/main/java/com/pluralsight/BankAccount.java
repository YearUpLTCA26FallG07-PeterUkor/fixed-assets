package com.pluralsight;

public class BankAccount implements Valuable {
    private String name;
    private double balance;

    // constructors
    public BankAccount(String name) {
        this.name = name;
        this.balance = 0;
    }

    public BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    // deposit adds money to balance
    public void deposit(double amount) {
        balance += amount;
    }

    // withdraw deducts money from balance
    public void withdraw(double amount) {
        balance -= amount;
    }

    // the account is worth whatever is in it
    @Override
    public double getValue() {
        return balance;
    }
}
