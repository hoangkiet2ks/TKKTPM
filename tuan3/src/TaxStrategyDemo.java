interface TaxStrategy {
    double calculateTax(double price);
}

class ConsumptionTax implements TaxStrategy {
    public double calculateTax(double price) { return price * 0.05; } // 5%
}

class VATTax implements TaxStrategy {
    public double calculateTax(double price) { return price * 0.10; } // 10%
}

class LuxuryTax implements TaxStrategy {
    public double calculateTax(double price) { return price * 0.30; } // 30%
}

class Product {
    private String name;
    private double basePrice;
    private TaxStrategy taxStrategy;

    public Product(String name, double basePrice, TaxStrategy taxStrategy) {
        this.name = name;
        this.basePrice = basePrice;
        this.taxStrategy = taxStrategy;
    }

    public void setTaxStrategy(TaxStrategy taxStrategy) {
        this.taxStrategy = taxStrategy;
    }

    public double getFinalPrice() {
        return basePrice + taxStrategy.calculateTax(basePrice);
    }
    
    public void showDetails() {
        System.out.println("San pham: " + name + " | Gia goc: $" + basePrice + " | Gia sau thue: $" + getFinalPrice());
    }
}

// --- MAIN CLASS ---
public class TaxStrategyDemo {
    public static void main(String[] args) {
        System.out.println("=== TEST STRATEGY PATTERN ===");
        Product laptop = new Product("MacBook Pro", 2000, new VATTax());
        laptop.showDetails();

        Product watch = new Product("Dong ho Rolex", 10000, new LuxuryTax());
        watch.showDetails();

        System.out.println("-> Thay doi chinh sach thue cua Rolex sang thue tieu dung thuong:");
        watch.setTaxStrategy(new ConsumptionTax());
        watch.showDetails();
    }
}