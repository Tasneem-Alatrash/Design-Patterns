public class Order {
    private OrderState state;

    public Order(){
        this.state = new PendingState();
        System.out.println("Order created - status: PENDING");
    }

    public void setState(OrderState state){
        this.state = state;
    }

    public void pay() { state.pay(this); }
    public void ship() { state.ship(this); }
    public void deliver(){ state.deliver(this); }
    public void cancel (){ state.cancel(this); }
}
