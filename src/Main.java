public class Main {
    public static void main(String[] args) {
        PaymentService shop = new PaymentService();

        shop.setStrategy(new CreditCardPayment());
        shop.checkout(333.0);

        shop.setStrategy(new PayPalPayment());
        shop.checkout(2232);
    }
}