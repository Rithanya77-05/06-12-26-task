package oop;

/**
 * PRINCIPLE 4: ABSTRACTION
 * ------------------------
 * Show WHAT something does and hide HOW it does it.
 * Java gives two tools: abstract classes and interfaces.
 *
 * The checkout code at the bottom only knows "PaymentMethod". It does not know
 * (or care) whether the money moves by UPI, card or net banking.
 */
public class AbstractionDemo {

    // ---------- Interface: a pure contract (no implementation) ----------
    interface Refundable {
        void refund(double amount);
    }

    // ---------- Abstract class: partial implementation + abstract steps ----------
    static abstract class PaymentMethod {

        // Template method: the fixed workflow that every payment follows
        public final boolean pay(double amount) {
            System.out.println("  Starting " + name() + " payment of " + amount);
            if (amount <= 0) {
                System.out.println("  [failed] Invalid amount");
                return false;
            }
            if (!authenticate()) {              // abstract step: HOW differs per method
                System.out.println("  [failed] Authentication failed");
                return false;
            }
            double total = amount + fee(amount); // abstract step
            transfer(total);                     // abstract step
            printReceipt(amount, total);
            return true;
        }

        // Details hidden in subclasses
        protected abstract String name();
        protected abstract boolean authenticate();
        protected abstract double fee(double amount);
        protected abstract void transfer(double total);

        // Shared (already implemented) behaviour
        private void printReceipt(double amount, double total) {
            System.out.printf("  [success] Paid %.2f (total charged %.2f) via %s%n", amount, total, name());
        }
    }

    // ---------- Concrete implementations ----------
    static class UpiPayment extends PaymentMethod implements Refundable {
        private final String upiId;

        UpiPayment(String upiId) { this.upiId = upiId; }

        @Override protected String name() { return "UPI"; }
        @Override protected boolean authenticate() {
            System.out.println("  Asking for UPI PIN of " + upiId + " ... OK");
            return true;
        }
        @Override protected double fee(double amount) { return 0; }
        @Override protected void transfer(double total) {
            System.out.println("  Debiting " + total + " from " + upiId);
        }
        @Override public void refund(double amount) {
            System.out.println("  Refunded " + amount + " to " + upiId + " instantly");
        }
    }

    static class CreditCardPayment extends PaymentMethod implements Refundable {
        private final String cardLast4;
        private final boolean otpCorrect;

        CreditCardPayment(String cardLast4, boolean otpCorrect) {
            this.cardLast4 = cardLast4;
            this.otpCorrect = otpCorrect;
        }

        @Override protected String name() { return "Credit card"; }
        @Override protected boolean authenticate() {
            System.out.println("  Sending OTP for card **** " + cardLast4 + " ... " + (otpCorrect ? "OK" : "WRONG OTP"));
            return otpCorrect;
        }
        @Override protected double fee(double amount) { return amount * 0.02; }   // 2% fee
        @Override protected void transfer(double total) {
            System.out.println("  Charging " + total + " to card **** " + cardLast4);
        }
        @Override public void refund(double amount) {
            System.out.println("  Refund of " + amount + " will reach the card in 5-7 days");
        }
    }

    static class NetBankingPayment extends PaymentMethod {      // not refundable
        @Override protected String name() { return "Net banking"; }
        @Override protected boolean authenticate() {
            System.out.println("  Redirecting to bank login ... OK");
            return true;
        }
        @Override protected double fee(double amount) { return 10; }               // flat fee
        @Override protected void transfer(double total) {
            System.out.println("  Bank transfer of " + total + " completed");
        }
    }

    // ---------- Client code: depends only on the abstraction ----------
    static void checkout(PaymentMethod method, double amount) {
        boolean ok = method.pay(amount);
        if (ok && method instanceof Refundable r) {
            r.refund(amount / 2);               // only possible for Refundable methods
        }
        System.out.println();
    }

    public static void run() {
        System.out.println("=== 4. ABSTRACTION ===");

        // PaymentMethod m = new PaymentMethod();   // <-- will NOT compile: abstract

        checkout(new UpiPayment("arun@upi"), 1200);
        checkout(new CreditCardPayment("4242", true), 5000);
        checkout(new CreditCardPayment("1111", false), 700);
        checkout(new NetBankingPayment(), 3000);
    }

    public static void main(String[] args) {
        run();
    }
}
