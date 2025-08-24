package org.example;


public class Main {
    public static void main(String[] args) {
        ConcurrentBank bank = new ConcurrentBank();

        BankAccount account1 = new BankAccount(1000, "Ivanod");
        BankAccount account2 = new BankAccount(500, "Petrov");

        bank.createAccount("Ivanov", account1);
        bank.createAccount("Petrov", account2);

        // Переводы в потоках
        Thread t1 = new Thread(() -> bank.transfer("Ivanov", "Petrov", 200));
        Thread t2 = new Thread(() -> bank.transfer("Petrov", "Ivanov", 100));
        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        System.out.println("Account1 balance: " + account1.getBalance());
        System.out.println("Account2 balance: " + account2.getBalance());
        System.out.println("Total balance: " + bank.getTotalBalance());
    }
    }
