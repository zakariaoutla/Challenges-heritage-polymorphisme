package Challenge3;

public class Chien extends Animal {

    public Chien(String name){
        super(name);
    }

    @Override
    public void faireSon() {
        System.out.println("Name: "+name+": He says: Woof!");
    }
}
