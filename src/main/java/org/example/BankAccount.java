package org.example;

import java.util.concurrent.atomic.AtomicInteger;

public class BankAccount {
    private final String id;
    private AtomicInteger wallet;

    public BankAccount(int initialBalance, String id) {
        this.wallet = new AtomicInteger(initialBalance);
        this.id = id;
    }
    public void deposit(int amount) {

        wallet.addAndGet(amount);
    }

    public void withdraw(int amount) {
        wallet.addAndGet(-amount);
    }

    public int getBalance() {
        return wallet.get();
    }

    public String getId() {
        return id;
    }
}
