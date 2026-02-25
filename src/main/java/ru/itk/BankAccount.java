package ru.itk;

public class BankAccount {
    private int balance;

    public BankAccount(int balance) {
        this.balance = balance;
    }

    public void deposit(int amount) {
        balance += amount;
    }

    public void withdraw(int amount) {

        if (balance >= amount) {
            balance -= amount;
        }

    }

    public int getBalance() {
        return balance;
    }

}