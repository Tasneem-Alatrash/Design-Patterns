public class Main {
    public static void main(String[] args) {
        WeatherService weatherService = new OpenMeteoAdapter();
        String[] cities = { "Jenin", "Ramallah", "Hebron", "Nablus", "Gaza" };

        System.out.println("========================");
        for (String city : cities) {
            double temp = weatherService.getTemperature(city);
            System.out.println("    " + city + ": " + temp + "°C");
        }
        System.out.println("========================");
    }
}