public class Main {
    public static void main(String[] args) {

        Order order1 = new Order();
        order1.pay();
        order1.ship();
        order1.deliver();

        System.out.println("==============================");
        Order order2 = new Order();
        order2.ship();
        order2.deliver();

        System.out.println("==============================");
        Order order3 = new Order();
        order3.cancel();
        order3.pay();

        System.out.println("==============================");
        Order order4 = new Order();
        order4.pay();
        order4.ship();
        order4.cancel();
        order4.deliver();
    }
}