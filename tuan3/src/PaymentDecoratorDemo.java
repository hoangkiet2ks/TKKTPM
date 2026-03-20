
interface Payment {
    double getAmount();
    String getDescription();
}

class CreditCardPayment implements Payment {
    private double baseAmount;
    public CreditCardPayment(double amount) { this.baseAmount = amount; }
    public double getAmount() { return baseAmount; }
    public String getDescription() { return "The Tin Dung"; }
}

class PayPalPayment implements Payment {
    private double baseAmount;
    public PayPalPayment(double amount) { this.baseAmount = amount; }
    public double getAmount() { return baseAmount; }
    public String getDescription() { return "PayPal"; }
}

abstract class PaymentDecorator implements Payment {
    protected Payment wrappedPayment;
    public PaymentDecorator(Payment payment) { this.wrappedPayment = payment; }
}

class ProcessingFeeDecorator extends PaymentDecorator {
    public ProcessingFeeDecorator(Payment payment) { super(payment); }
    public double getAmount() { return wrappedPayment.getAmount() + 5.0; } 
    public String getDescription() { return wrappedPayment.getDescription() + " (+ $5 Phí xử lý)"; }
}

class DiscountDecorator extends PaymentDecorator {
    public DiscountDecorator(Payment payment) { super(payment); }
    public double getAmount() { return wrappedPayment.getAmount() * 0.9; }
    public String getDescription() { return wrappedPayment.getDescription() + " (Giam gia 10%)"; }
}

public class PaymentDecoratorDemo {
    public static void main(String[] args) {
        System.out.println("=== TEST DECORATOR PATTERN ===");
        
        Payment myPayment = new CreditCardPayment(100.0);
        System.out.println("1. Co ban: " + myPayment.getDescription() + " -> Tien: $" + myPayment.getAmount());

        myPayment = new ProcessingFeeDecorator(myPayment);
        System.out.println("2. Them phi: " + myPayment.getDescription() + " -> Tien: $" + myPayment.getAmount());

        myPayment = new DiscountDecorator(myPayment);
        System.out.println("3. Tham giam gia: " + myPayment.getDescription() + " -> Tien: $" + myPayment.getAmount());
    }
}