package ATM_service;

import java.util.Scanner;

import ATM_service.model.ATM;
import ATM_service.model.User;

public class Main {
    public static void main(String args[]) {
        ATM atm = new ATM();
        Scanner sc = new Scanner(System.in);
        outer: while (true) {
            System.out.println("\n\nWelcome to UPK bank\nSelect any one of the options below\n1.Admin\n2.User\n3.Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("\n\nWelcome to Admin Panel\n1.Add User\n2.Remove User\n3.Exit");
                    int adminChoice = sc.nextInt();
                    switch (adminChoice) {
                        case 1:
                            System.out.println("Enter account number");
                            long accountNumber = sc.nextLong();
                            System.out.println("Enter pin");
                            int pin = sc.nextInt();
                            System.out.println("Enter balance");
                            int balance = sc.nextInt();
                            User user = new User();
                            user.setUser(accountNumber, pin, balance);
                            atm.addUser(user);
                            break;
                        case 2:
                            System.out.println("Enter account number");
                            long accountNumber2 = sc.nextLong();
                            atm.removeUser(accountNumber2);
                            break;
                        case 3:
                            break;
                        default:
                            System.out.println("Invalid choice");
                    }
                    break;
                case 2:
                    inner: while (true) {
                        System.out.println(
                                "\n\nWelcome to User Panel\n1.Withdraw\n2.Deposit\n3.Check Balance\n4.Change Pin\n5.Exit");
                        int userChoice = sc.nextInt();
                        switch (userChoice) {
                            case 1:
                                System.out.println("Enter account number");
                                long accountNumber = sc.nextLong();
                                System.out.println("Enter pin");
                                int pin = sc.nextInt();
                                System.out.println("Enter amount");
                                int amount = sc.nextInt();
                                atm.withdraw(accountNumber, pin, amount);
                                break;
                            case 2:
                                System.out.println("Enter account number");
                                long accountNumber2 = sc.nextLong();
                                System.out.println("Enter pin");
                                int pin2 = sc.nextInt();
                                System.out.println("Enter amount");
                                int amount2 = sc.nextInt();
                                atm.deposit(accountNumber2, pin2, amount2);
                                break;
                            case 3:
                                System.out.println("Enter account number");
                                long accountNumber3 = sc.nextLong();
                                System.out.println("Enter pin");
                                int pin3 = sc.nextInt();
                                atm.checkBalance(accountNumber3, pin3);
                                break;
                            case 4:
                                System.out.println("Enter account number");
                                long accountNumber4 = sc.nextLong();
                                System.out.println("Enter old pin");
                                int oldPin = sc.nextInt();
                                System.out.println("Enter new pin");
                                int newPin = sc.nextInt();
                                atm.changePin(accountNumber4, oldPin, newPin);
                                break;
                            case 5:
                                break inner;
                            default:
                                System.out.println("Invalid choice");
                        }
                    }
                    break;
                case 3:
                    break outer;
                default:
                    System.out.println("Invalid choice");
            }
        }
        sc.close();
    }
}
