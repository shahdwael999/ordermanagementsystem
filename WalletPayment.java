package ordermanagement;

public class WalletPayment implements PaymentMethod {
    private String phoneNumber;
    private double balance;

    public WalletPayment(String phoneNumber, double balance) {

        if (phoneNumber != null && phoneNumber.matches("01\\d{9}")) {
            this.phoneNumber = phoneNumber;
        } else {
            throw new IllegalArgumentException("Invalid phone number");
        }

        if (balance >= 0) {
            this.balance = balance;
        } else {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
    }

    public String getName() {
        return "Wallet " + phoneNumber;
    }

    public double calculateFee(double orderTotal) {
        return 0.00;
    }

    public boolean pay(double amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        }

        return false;
    }
}



