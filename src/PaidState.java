public class PaidState implements OrderState{

    @Override
    public void pay(Order order) {
        System.out.println("Order is already paid");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Order shipped — it is on the way");
        order.setState(new ShippedState());
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Cannot deliver — order must be shipped first");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Order has been cancelled");
        order.setState(new CancelledState());
    }
}
