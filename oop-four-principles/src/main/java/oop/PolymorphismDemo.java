package oop;

/**
 * PRINCIPLE 3: POLYMORPHISM  ("many forms")
 * -----------------------------------------
 * The same method call behaves differently depending on the object.
 *
 *  a) Compile-time polymorphism = METHOD OVERLOADING
 *     same method name, different parameters, decided when compiling.
 *  b) Run-time polymorphism = METHOD OVERRIDING
 *     a parent-type variable holds a child object; Java picks the child's
 *     version of the method while the program runs.
 */
public class PolymorphismDemo {

    // ---------- (a) Overloading ----------
    static class Printer {
        void print(String text) {
            System.out.println("  [text]   " + text);
        }

        void print(int number) {
            System.out.println("  [int]    " + number);
        }

        void print(double amount, String currency) {
            System.out.printf("  [amount] %.2f %s%n", amount, currency);
        }

        void print(String label, double... values) {      // varargs version
            double sum = 0;
            for (double v : values) sum += v;
            System.out.printf("  [sum]    %s = %.2f%n", label, sum);
        }
    }

    // ---------- (b) Overriding ----------
    static abstract class Account {
        protected final String holder;
        protected double balance;

        Account(String holder, double balance) {
            this.holder = holder;
            this.balance = balance;
        }

        // Every account type charges its monthly fee in its own way
        abstract double monthlyFee();

        String type() {
            return "Account";
        }
    }

    static class BasicAccount extends Account {
        BasicAccount(String holder, double balance) { super(holder, balance); }

        @Override double monthlyFee() { return 50; }                       // flat fee
        @Override String type()       { return "Basic"; }
    }

    static class PremiumAccount extends Account {
        PremiumAccount(String holder, double balance) { super(holder, balance); }

        @Override double monthlyFee() { return balance > 100000 ? 0 : 200; } // waived for rich customers
        @Override String type()       { return "Premium"; }
    }

    static class StudentAccount extends Account {
        StudentAccount(String holder, double balance) { super(holder, balance); }

        @Override double monthlyFee() { return 0; }                          // always free
        @Override String type()       { return "Student"; }
    }

    public static void run() {
        System.out.println("=== 3. POLYMORPHISM ===");

        System.out.println("-- a) Overloading (compile time) --");
        Printer p = new Printer();
        p.print("Hello");                    // print(String)
        p.print(42);                         // print(int)
        p.print(1999.5, "INR");              // print(double, String)
        p.print("Total", 10, 20.5, 30);      // print(String, double...)

        System.out.println("-- b) Overriding (run time) --");
        // One array of the PARENT type holding DIFFERENT child objects
        Account[] accounts = {
                new BasicAccount("Arun", 8000),
                new PremiumAccount("Meena", 250000),
                new PremiumAccount("Karthik", 40000),
                new StudentAccount("Divya", 3000)
        };

        double totalFees = 0;
        for (Account a : accounts) {
            // Same call a.monthlyFee(): Java chooses the right version for each object
            double fee = a.monthlyFee();
            totalFees += fee;
            System.out.printf("  %-8s %-8s balance %9.2f -> fee %.2f%n",
                    a.holder, a.type(), a.balance, fee);
        }
        System.out.printf("  Total fees collected: %.2f%n", totalFees);
        System.out.println();
    }

    public static void main(String[] args) {
        run();
    }
}
