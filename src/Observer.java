public interface Observer {
    void receive(String sender, String message);
    String getName();
}
