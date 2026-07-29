import java.util.*;

public class HttpRequest {
    private final String url;
    private final String method;
    private final Map<String, String> headers;
    private final String body;
    private final int timeout;
    public HttpRequest(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.headers = builder.headers;
        this.body = builder.body;
        this.timeout = builder.timeout;
    }
    @Override
    public String toString() {
        return method + " " + url + "\n"
                + "  Headers: " + headers + "\n"
                + "  Body: " + body + "\n"
                + "  Timeout: " + timeout + "s";
    }

    public static class Builder{
        private final String url;
        private String method = "GET";
        private  Map<String, String> headers = new HashMap<>();
        private  String body = "";
        private  int timeout = 30;

        public Builder(String url) {
            this.url = url;
        }
        public Builder setMethod(String method){
            this.method = method;
            return this;
        }
        public Builder setHeaders(String key, String value){
            this.headers.put(key , value) ;
            return this;
        }
        public Builder setBody (String body){
            this.body = body ;
            return this;
        }
        public Builder setTimeout (int timeout){
            this.timeout = timeout ;
            return this;
        }

        public HttpRequest build(){
            HttpRequest  httpRequest= new HttpRequest(this);
            return httpRequest ;
        }

    }
}
