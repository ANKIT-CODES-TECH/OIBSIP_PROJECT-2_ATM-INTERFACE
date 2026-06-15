import java.util.Scanner;

import model.Account;
import service.ATMService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account account =
                new Account(
                        "admin",
                        "1234",
                        10000);

        System.out.println(
                "===== ATM LOGIN =====");

        System.out.print(
                "Enter User ID : ");

        String userId =
                sc.nextLine();

        System.out.print(
                "Enter PIN : ");

        String pin =
                sc.nextLine();

        if(!userId.equals(
                account.getUserId())
                ||
                !pin.equals(
                        account.getPin())) {

            System.out.println(
                    "Invalid User ID or PIN");

            return;
        }

        ATMService atm =
                new ATMService(account);

        while(true) {

            System.out.println(
                    "\n===== ATM MENU =====");

            System.out.println(
                    "1. Transactions History");

            System.out.println(
                    "2. Withdraw");

            System.out.println(
                    "3. Deposit");

            System.out.println(
                    "4. Transfer");

            System.out.println(
                    "5. Quit");

            System.out.print(
                    "Enter Choice : ");

            int choice =
                    sc.nextInt();

            switch(choice) {

                case 1:

                    atm.showHistory();

                    break;

                case 2:

                    System.out.print(
                            "Enter Amount : ");

                    double withdrawAmount =
                            sc.nextDouble();

                    atm.withdraw(
                            withdrawAmount);

                    atm.showBalance();

                    break;

                case 3:

                    System.out.print(
                            "Enter Amount : ");

                    double depositAmount =
                            sc.nextDouble();

                    atm.deposit(
                            depositAmount);

                    atm.showBalance();

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print(
                            "Enter Receiver User ID : ");

                    String receiver =
                            sc.nextLine();

                    System.out.print(
                            "Enter Amount : ");

                    double transferAmount =
                            sc.nextDouble();

                    atm.transfer(
                            transferAmount,
                            receiver);

                    atm.showBalance();

                    break;

                case 5:

                    System.out.println(
                            "Thank You");

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }
}