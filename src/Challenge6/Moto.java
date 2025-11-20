package Challenge6;

public class Moto extends Vehicule{
    public Moto(String marque, String modele) {
        super(marque, modele);
    }

    @Override
    public void demarrer() {
        System.out.println("Marque: "+getMarque()+ " -Modele: "+ getModele() +": Starts with the start button ");
    }
}
