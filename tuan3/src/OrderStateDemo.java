
interface OrderState {
    void handleRequest(Order order);
}

class NewState implements OrderState {
    public void handleRequest(Order order) {
        System.out.println("[Moi tao]: Dang kiem tra thong tin don hang...");
        order.setState(new ProcessingState());
    }
}

class ProcessingState implements OrderState {
    public void handleRequest(Order order) {
        System.out.println("[Dang xu ly]: Dang dong goi va van chuyen...");
        order.setState(new DeliveredState());
    }
}

class DeliveredState implements OrderState {
    public void handleRequest(Order order) {
        System.out.println("[Da giao]: CCap nhat trang thai don hang la da giao thanh cong.");
    }
}

class CancelledState implements OrderState {
    public void handleRequest(Order order) {
        System.out.println("[HHuy]: Da huy don hang va dang hoan tien.");
    }
}

class Order {
    private OrderState state;

    public Order() {
        this.state = new NewState();
    }
    public void setState(OrderState state) { 
        this.state = state; 
    }
    public void process() { 
        state.handleRequest(this); 
    }
}

// --- MAIN CLASS ---
public class OrderStateDemo {
    public static void main(String[] args) {
        System.out.println("=== TEST STATE PATTERN ===");
        Order myOrder = new Order();
        
        myOrder.process(); 
        myOrder.process(); 
        myOrder.process();

        System.out.println("--- Don hang khac bi huy ---");
        Order cancelledOrder = new Order();
        cancelledOrder.process();
        cancelledOrder.setState(new CancelledState()); 
        cancelledOrder.process();
    }
}