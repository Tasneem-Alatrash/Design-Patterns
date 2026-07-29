public interface Group {
    void subscribe(Observer m);
    void unsubscribe(Observer m);
    void notifyAllSubscribers(Observer sender , String Message);
}
