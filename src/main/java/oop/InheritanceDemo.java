package oop;

/**
 * PRINCIPLE 2: INHERITANCE
 * ------------------------
 * A child class reuses the fields and methods of a parent class ("is-a"
 * relationship) and can add or change behaviour.
 *
 * Hierarchy used here:
 *
 *            Account
 *            /     \
 *   SavingsAccount  CurrentAccount
 *        |
 *   StudentSavingsAccount        (multilevel inheritance)
 */
public class InheritanceDemo {

    // ---------- Parent (super) class ----------
    static class Account {
        protected final String accountNumber;
        protected final String holderName;
        protected double balance;

        Account(String accountNumber, String holderName, double balance) {
            this.accountNumber = accountNumber;
            this.holderName = holderName;
            this.balance = balance;
        }

        void deposit(double amount) {
            balance += amount;
        }

        boolean withdraw(double amount) {
            if (amount > balance) return false;
            balance -= amount;
            return true;
        }

        String describe() {
            return String.format("%s | %s | balance %.2f", accountNumber, holderName, balance);
        }
    }

    // ---------- Child 1: inherits everything, adds interest ----------
    static class SavingsAccount extends Account {
        protected final double interestRatePercent;

        SavingsAccount(String no, String holder, double balance, double interestRatePercent) {
            super(no, holder, balance);                 // call parent constructor
            this.interestRatePercent = interestRatePercent;
        }

        void addInterest() {                            // NEW behaviour
            double interest = balance * interestRatePercent / 100;
            deposit(interest);                          // reused from Account
            System.out.printf("  %s earned interest %.2f%n", holderName, interest);
        }

        @Override
        String describe() {                             // extends parent behaviour
            return super.describe() + String.format(" | rate %.1f%%", interestRatePercent);
        }
    }

    // ---------- Child 2: overrides withdraw to allow overdraft ----------
    static class CurrentAccount extends Account {
        private final double overdraftLimit;

        CurrentAccount(String no, String holder, double balance, double overdraftLimit) {
            super(no, holder, balance);
            this.overdraftLimit = overdraftLimit;
        }

        @Override
        boolean withdraw(double amount) {               // changed behaviour
            if (amount > balance + overdraftLimit) return false;
            balance -= amount;                          // may go negative (overdraft)
            return true;
        }

        @Override
        String describe() {
            return super.describe() + String.format(" | overdraft limit %.2f", overdraftLimit);
        }
    }

    // ---------- Grandchild: multilevel inheritance ----------
    static class StudentSavingsAccount extends SavingsAccount {
        StudentSavingsAccount(String no, String holder, double balance) {
            super(no, holder, balance, 5.0);            // students get a higher rate
        }

        @Override
        boolean withdraw(double amount) {
            if (amount > 5000) {
                System.out.println("  [rejected] Student accounts: max 5000 per withdrawal");
                return false;
            }
            return super.withdraw(amount);
        }
    }

    public static void run() {
        System.out.println("=== 2. INHERITANCE ===");

        SavingsAccount savings = new SavingsAccount("SAV-2001", "Meena", 10000, 4.0);
        savings.deposit(2000);          // inherited from Account
        savings.addInterest();          // defined in SavingsAccount
        System.out.println("  " + savings.describe());

        CurrentAccount current = new CurrentAccount("CUR-3001", "Ravi", 1000, 2000);
        System.out.println("  Withdraw 2500 (overdraft): " + current.withdraw(2500));
        System.out.println("  Withdraw 1000 (too much) : " + current.withdraw(1000));
        System.out.println("  " + current.describe());

        StudentSavingsAccount student = new StudentSavingsAccount("STU-4001", "Divya", 20000);
        student.withdraw(8000);         // blocked by the grandchild's rule
        student.withdraw(3000);         // allowed (goes to SavingsAccount -> Account)
        student.addInterest();
        System.out.println("  " + student.describe());

        // Every child "is an" Account
        System.out.println("  student instanceof SavingsAccount? " + (student instanceof SavingsAccount));
        System.out.println("  student instanceof Account?        " + (student instanceof Account));
        System.out.println();
    }

    public static void main(String[] args) {
        run();
    }
}
