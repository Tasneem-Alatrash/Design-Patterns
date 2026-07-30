public class Main {
    public static void main(String[] args) {
        System.out.println("=== Business Class Booking ===");
        FlightClassFactory businessFactory = new BusinessFactory();
        bookFlight(businessFactory);

        System.out.println("=== Economy Class Booking ===");
        FlightClassFactory economyFactory = new EconomyFactory();
        bookFlight(economyFactory);
    }
    static void bookFlight(FlightClassFactory factory) {
        Seat seat = factory.createSeat();
        Meal meal = factory.createMeal();
        Baggage baggage = factory.createBaggage();

        seat.showSeat();
        meal.showMeal();
        baggage.showBaggage();
    }
}