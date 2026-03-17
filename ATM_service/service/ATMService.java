package ATM_service.service;

public interface ATMService {
    void withdraw(long accountNumber, int pin, int amount);

    void deposit(long accountNumber, int pin, int amount);

    void checkBalance(long accountNumber, int pin);

    void changePin(long accountNumber, int oldPin, int newPin);
}