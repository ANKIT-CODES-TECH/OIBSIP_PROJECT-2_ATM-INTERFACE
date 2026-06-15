package model;

import java.util.ArrayList;

public class Account {

    private String userId;
    private String pin;
    private double balance;

    private ArrayList<String> history =
            new ArrayList<>();

    public Account(String userId,
                   String pin,
                   double balance) {

        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
    }

    public String getUserId() {
        return userId;
    }

    public String getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {

        balance += amount;

        history.add(
                "Deposited Rs." + amount);
    }

    public boolean withdraw(double amount) {

        if(amount > balance) {
            return false;
        }

        balance -= amount;

        history.add(
                "Withdrawn Rs." + amount);

        return true;
    }

    public boolean transfer(double amount,
                            String receiverId) {

        if(amount > balance) {
            return false;
        }

        balance -= amount;

        history.add(
                "Transferred Rs."
                        + amount
                        + " to "
                        + receiverId);

        return true;
    }

    public ArrayList<String> getHistory() {
        return history;
    }
}