public class BusinessFactory implements FlightClassFactory{
    @Override
    public Seat createSeat() {
        return new BusinessSeat();
    }

    @Override
    public Meal createMeal() {
        return new BusinessMeal();
    }

    @Override
    public Baggage createBaggage() {
        return new BusinessBaggage();
    }
}
