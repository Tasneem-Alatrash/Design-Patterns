import java.util.ArrayList;
import java.util.List;

public class ChatGroup implements Group {
    private String name;
    private List<Observer> observerList ;
    public ChatGroup(String name){
        this.name = name;
        this.observerList = new ArrayList<>();
    }

    @Override
    public void subscribe(Observer o) {
        observerList.add(o);
    }

    @Override
    public void unsubscribe(Observer o) {
        observerList.remove(o);
    }

    @Override
    public void notifyAllSubscribers(Observer sender , String message) {
        for (Observer observer: observerList){
            if(observer != sender){
                observer.receive(sender.getName() , message );
            }
        }
    }
}
