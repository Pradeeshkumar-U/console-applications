package ATM_service.model;

import java.util.HashMap;

import ATM_service.service.ATMService;

public class ATM implements ATMService {

    private HashMap<Long, User> users = new HashMap<>();

    public void addUser(User user) {
        if (users.containsKey(user.getAccountNumber())) {
            System.out.println("User already Exists");
            return;
        }
        System.out.println("User added Successfully");
        users.put(user.getAccountNumber(), user);
    }

    public void removeUser(long accountNumber) {
        if (!users.containsKey(accountNumber)) {
            System.out.println("User not found");
            return;
        }
        System.out.println("User removed Successfully");
        users.remove(accountNumber);
    }

    public User getUser(long accountNumber) {
        if (!users.containsKey(accountNumber)) {
            return null;
        }
        return users.get(accountNumber);
    }

    @Override
    public void withdraw(long accountNumber, int pin, int amount) {
        User user = getUser(accountNumber);
        if (user == null) {
            System.out.println("User not found");
        } else if (user.getPin() != pin) {
            System.out.println("Invalid pin");
        } else if (user.getBalance() < amount) {
            System.out.println("Insufficient balance");
        } else {
            user.setBalance(user.getBalance() - amount);
            System.out.println("Withdrawal successful");
        }
    }

    @Override
    public void deposit(long accountNumber, int pin, int amount) {
        User user = getUser(accountNumber);
        if (user == null) {
            System.out.println("User not found");
        } else if (user.getPin() != pin) {
            System.out.println("Invalid pin");
        } else {
            user.setBalance(user.getBalance() + amount);
            System.out.println("Deposit successful");
        }
    }

    @Override
    public void checkBalance(long accountNumber, int pin) {
        User user = getUser(accountNumber);
        if (user == null) {
            System.out.println("User not found");
        } else if (user.getPin() != pin) {
            System.out.println("Invalid pin");
        } else {
            System.out.println("Balance: " + user.getBalance());
        }
    }

    @Override
    public void changePin(long accountNumber, int oldPin, int newPin) {
        User user = getUser(accountNumber);
        if (user == null) {
            System.out.println("User not found");
        } else if (user.getPin() != oldPin) {
            System.out.println("Invalid pin");
        } else {
            user.setPin(newPin);
            System.out.println("Pin changed successfully");
        }
    }
}