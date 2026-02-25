package ru.itk;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ConcurrentBank {

    private final ConcurrentHashMap<Integer, BankAccount> accounts = new ConcurrentHashMap<>();
    private final AtomicInteger accountIdGenerator = new AtomicInteger(1);

    public BankAccount createAccount(int balance) {

        BankAccount account = new BankAccount(balance);
        accounts.put(accountIdGenerator.getAndIncrement(), account);

        return account;

    }

    public synchronized void transfer(BankAccount from, BankAccount to, int amount) {

        if (from.getBalance() >= amount) {
            from.withdraw(amount);
            to.deposit(amount);
        }

    }

    public long getTotalBalance() {
        return accounts.values().stream()
                .mapToLong(BankAccount::getBalance)
                .sum();
    }

}