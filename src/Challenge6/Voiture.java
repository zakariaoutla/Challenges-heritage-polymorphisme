package Challenge6;

public class Voiture extends Vehicule{

    public Voiture(String marque, String modele) {
        super(marque, modele);
    }


    @Override
    public void demarrer() {
        System.out.println("Marque: "+getMarque()+ " -Modele: "+ getModele() +": Starts by turning the key ");
    }
}
