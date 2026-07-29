public class Main {
    public static void main(String[] args) {

        HttpRequest req1 = new HttpRequest.Builder("https://api.weather.com")
                .build();


        HttpRequest req2 = new HttpRequest.Builder("https://api.github.com/user")
                .setMethod("POST")
                .setHeaders("Content-Type", "application/json")
                .setHeaders("Authorization", "Bearer token123")
                .setBody("{\"username\": \"tasneem\"}")
                .setTimeout(60)
                .build();

        System.out.println(req1);
        System.out.println("*==============================*");
        System.out.println(req2);
    }
}