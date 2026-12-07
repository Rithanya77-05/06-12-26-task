package oop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * PRINCIPLE 1: ENCAPSULATION
 * --------------------------
 * Hide the internal data of a class (private fields) and allow access only
 * through public methods that enforce rules.
 *
 * Here the balance can NEVER be changed directly. The only way is deposit()
 * or withdraw(), which validate every change.
 */
public class EncapsulationDemo {

    static class BankAccount {
        // private = hidden from the outside world
        private final String accountNumber;   // final: cannot change after creation
        private final String holderName;
        private double balance;
        private final List<String> history = new ArrayList<>();

        BankAccount(String accountNumber, String holderName, double openingBalance) {
            if (openingBalance < 0) {
                throw new IllegalArgumentException("Opening balance cannot be negative");
            }
            this.accountNumber = accountNumber;
            this.holderName = holderName;
            this.balance = openingBalance;
            history.add("OPEN    +" + openingBalance);
        }

        // Getters: read-only access
        public String getAccountNumber() { return accountNumber; }
        public String getHolderName()    { return holderName; }
        public double getBalance()       { return balance; }

        // No setBalance()! Changes go through methods that protect the data.
        public void deposit(double amount) {
            if (amount <= 0) {
                System.out.println("  [rejected] Deposit must be positive: " + amount);
                return;
            }
            balance += amount;
            history.add("DEPOSIT +" + amount);
        }

        public boolean withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("  [rejected] Withdrawal must be positive: " + amount);
                return false;
            }
            if (amount > balance) {
                System.out.println("  [rejected] Insufficient funds. Balance=" + balance + ", asked=" + amount);
                return false;
            }
            balance -= amount;
            history.add("WITHDRAW -" + amount);
            return true;
        }

        // Return a read-only view so outsiders cannot edit our internal list
        public List<String> getHistory() {
            return Collections.unmodifiableList(history);
        }
    }

    public static void run() {
        System.out.println("=== 1. ENCAPSULATION ===");
        BankAccount acc = new BankAccount("ACC-1001", "Arun", 5000);

        // acc.balance = 1_000_000;   // <-- will NOT compile: balance is private

        acc.deposit(1500);
        acc.deposit(-200);       // invalid: rejected by the method
        acc.withdraw(800);
        acc.withdraw(99999);     // invalid: more than balance

        System.out.println("  Holder : " + acc.getHolderName());
        System.out.println("  Balance: " + acc.getBalance());
        System.out.println("  History: " + acc.getHistory());

        try {
            acc.getHistory().add("HACK +1000000");   // unmodifiable list
        } catch (UnsupportedOperationException e) {
            System.out.println("  [blocked] History list cannot be edited from outside");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        run();
    }
}
