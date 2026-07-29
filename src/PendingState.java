public class PendingState implements OrderState{
    @Override
    public void pay(Order order) {
        System.out.println("Payment received — order is now PAID");
        order.setState(new PaidState());
    }

    @Override
    public void ship(Order order) {
        System.out.println("Cannot ship — you must pay first");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Cannot deliver — you must pay first");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Order has been cancelled");
        order.setState(new CancelledState());
    }
}
