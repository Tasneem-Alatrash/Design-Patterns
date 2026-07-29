public class JsonHelper {
    public static double extractNumber(String json, String key) {
        String search = "\"" + key + "\":";
        int start = json.indexOf(search);
        if (start == -1) throw new RuntimeException("Key not found: " + key);
        start += search.length();

        while (start < json.length() && json.charAt(start) == ' ') start++;

        int end = start;
        while (end < json.length() &&
                "0123456789.-".indexOf(json.charAt(end)) != -1) {
            end++;
        }
        return Double.parseDouble(json.substring(start, end));
    }
}