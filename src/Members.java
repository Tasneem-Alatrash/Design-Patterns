public class Members implements Observer{
    private String name ;
    public Members(String name){
        this.name = name;
    }

    @Override
    public void receive(String sender, String message) {
        System.out.println(name + " received from " + sender + ": " + message);
    }

    @Override
    public String getName() {
        return name;
    }
}
