package ATM_service.model;

public class User {
    private long accountNumber;
    private int pin;
    private int balance;

    public void setUser(long accountNumber, int pin, int balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public int getPin() {
        return pin;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int amount) {
        this.balance = amount;
        return;
    }

    public void setPin(int pin) {
        this.pin = pin;
        return;
    }
}
