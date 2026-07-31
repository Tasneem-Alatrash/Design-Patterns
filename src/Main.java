public class Main {
    public static void main(String[] args) {
        ChatGroup group = new ChatGroup("BE Group");

        Members tasneem = new Members("tasneem");
        Members soma  = new Members("soma");
        Members maher  = new Members("maher");

        group.subscribe(tasneem);
        group.subscribe(soma);
        group.subscribe(maher);


        group.notifyAllSubscribers(tasneem , "Welcome to the Group");
    }
}