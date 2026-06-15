package service;

import model.Account;

public class ATMService {

    private Account account;

    public ATMService(Account account) {
        this.account = account;
    }

    public void showHistory() {

        if(account.getHistory().isEmpty()) {

            System.out.println(
                    "No Transactions Found");

            return;
        }

        for(String transaction :
                account.getHistory()) {

            System.out.println(
                    transaction);
        }
    }

    public void deposit(double amount) {

        account.deposit(amount);

        System.out.println(
                "Amount Deposited Successfully");
    }

    public void withdraw(double amount) {

        if(account.withdraw(amount)) {

            System.out.println(
                    "Withdrawal Successful");
        }
        else {

            System.out.println(
                    "Insufficient Balance");
        }
    }

    public void transfer(double amount,
                         String receiverId) {

        if(account.transfer(amount,
                receiverId)) {

            System.out.println(
                    "Transfer Successful");
        }
        else {

            System.out.println(
                    "Insufficient Balance");
        }
    }

    public void showBalance() {

        System.out.println(
                "Current Balance : Rs."
                        + account.getBalance());
    }
}