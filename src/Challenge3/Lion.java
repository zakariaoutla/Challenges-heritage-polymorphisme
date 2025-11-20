package Challenge3;

public class Lion extends Animal {
    public Lion(String name){
        super(name);
    }


    @Override
    public void faireSon() {
        System.out.println("Name: "+name+": He says: Roar");
    }
}
