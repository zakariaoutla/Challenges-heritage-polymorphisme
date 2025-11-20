package Challenge3;

public class Chat extends Animal {
    public Chat(String name){
        super(name);

    }
    @Override
    public void faireSon() {
        System.out.println("Name: "+name+": He says: Meow!");
    }


}
