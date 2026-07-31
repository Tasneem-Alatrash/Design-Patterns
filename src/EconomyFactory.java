public class EconomyFactory implements FlightClassFactory{
    @Override
    public Seat createSeat() {
        return new EconomySeat();
    }

    @Override
    public Meal createMeal() {
        return new EconomyMeal();
    }

    @Override
    public Baggage createBaggage() {
        return new EconomyBaggage();
    }
}
