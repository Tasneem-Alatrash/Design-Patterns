public class ShippedState implements OrderState{
    @Override
    public void pay(Order order) {
        System.out.println("Order is already paid");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Order has already shipped");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Order delivered successfully");
        order.setState(new DeliveredState());
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Cannot cancel — order has already shipped");
    }
}
