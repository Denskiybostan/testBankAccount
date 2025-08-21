package org.example;

import java.util.concurrent.atomic.AtomicInteger;

public class BankAccount {
    private AtomicInteger wallet;

    public BankAccount(int initialBalance) {
        this.wallet = new AtomicInteger(initialBalance);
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
}
