package Challenge6;

public class Camion extends Vehicule {
    public Camion(String marque, String modele) {
        super(marque, modele);
    }

    @Override
    public void demarrer() {
        System.out.println("Marque: "+getMarque()+ " -Modele: "+ getModele() +": Starts after preheating ");
    }
}
