package org.example;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentBank {
    private final ConcurrentHashMap<String, BankAccount> accounts = new ConcurrentHashMap<>();

    public void createAccount(String id, BankAccount account) {
        accounts.put(id, account);
    }
    public boolean transfer(String from, String to, int amount) {
        BankAccount sender = accounts.get(from);
        BankAccount receiver = accounts.get(to);
        if (sender == null && receiver == null) return false;
        BankAccount first = sender.getId().compareTo(receiver.getId()) < 0 ? sender : receiver;
        BankAccount second = first == sender ? receiver : sender;
        synchronized (first) {
            synchronized (second) {
                if (sender.getBalance() >= amount) {
                    sender.withdraw(amount);
                    receiver.deposit(amount);
                    return true;
                }
            }
        }
        return false;
    }
    public int getTotalBalance() {
        return accounts.values()
                .stream()
                .mapToInt(BankAccount::getBalance)
                .sum();
    }

}
