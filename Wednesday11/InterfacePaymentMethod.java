package Wednesday11;

// Interface
interface PaymentMethod {
    void pay(double amount);
}

// CreditCard class
class CreditCard implements PaymentMethod {

    public void pay(double amount) {
        System.out.println("Payment of " + amount + " done using Credit Card.");
    }
}

// UPI class
class UPI implements PaymentMethod {

    public void pay(double amount) {
        System.out.println("Payment of " + amount + " done using UPI.");
    }
}

// Main class
public class InterfacePaymentMethod {

    public static void main(String[] args) {

        PaymentMethod p1 = new CreditCard();
        p1.pay(500);

        PaymentMethod p2 = new UPI();
        p2.pay(300);
    }
}