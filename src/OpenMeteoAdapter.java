public class OpenMeteoAdapter implements  WeatherService{
    @Override
    public double getTemperature(String city) {
        try{
            String geoUrl = "https://geocoding-api.open-meteo.com/v1/search?name="
                    + city + "&count=1&language=en&format=json";

            String geoJson = HttpHelper.get(geoUrl);

            double latitude =  JsonHelper.extractNumber(geoJson , "latitude");
            double longitude =  JsonHelper.extractNumber(geoJson , "longitude");

            String watherUrl = "https://api.open-meteo.com/v1/forecast?latitude="+
                    latitude + "&longitude=" + longitude + "&current_weather=true";

            String watherJson = HttpHelper.get(watherUrl);

            int weatherStart = watherJson.indexOf("\"current_weather\":");
            String weatherPart = watherJson.substring(weatherStart);

            double temperature = JsonHelper.extractNumber(weatherPart , "temperature");



            return temperature;
        } catch (Exception e){
            throw new RuntimeException("Failed to get weather for " + city, e);
        }
    }
}
