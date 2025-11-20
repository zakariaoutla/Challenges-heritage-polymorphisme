package Challenge5;

public class PaiementCash extends Paiement {

    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement de " + montant + " effectué en CASH.");
    }
}
