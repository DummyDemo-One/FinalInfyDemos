package junitdemos;

public class BankService {

    public double deposit(double balance, double amount) {
        return balance + amount;
    }

    public double withdraw(double balance, double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        return balance - amount;
    }

    public double calculateInterest(double balance) {
        return balance * 0.05; // 5% interest
    }

}
