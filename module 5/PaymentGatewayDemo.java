class Payment {
    void makePayment(double amount) {
        System.out.println("Processing payment of Rs." + amount);
    }
}

class CreditCardPayment extends Payment {
    @Override
    void makePayment(double amount) {
        System.out.println("Payment of Rs." + amount + " made using Credit Card.");
    }
}

class DebitCardPayment extends Payment {
    @Override
    void makePayment(double amount) {
        System.out.println("Payment of Rs." + amount + " made using Debit Card.");
    }
}

class UPIPayment extends Payment {
    @Override
    void makePayment(double amount) {
        System.out.println("Payment of Rs." + amount + " made using UPI.");
    }
}

public class PaymentGatewayDemo {
    public static void main(String[] args) {

        // Superclass reference
        Payment payment;

        payment = new CreditCardPayment();
        payment.makePayment(5000);

        payment = new DebitCardPayment();
        payment.makePayment(2500);

        payment = new UPIPayment();
        payment.makePayment(1000);
    }
}