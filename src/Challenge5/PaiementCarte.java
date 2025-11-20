package Challenge5;

public class PaiementCarte extends Paiement {
    String numeroCarte;

    public PaiementCarte(String numeroCarte){
        this.numeroCarte = numeroCarte;
    }

    @Override
    public void  effectuerPaiement(double montant) {
        System.out.println("Paiement de " + montant + " effectué par CARTE numéro : " + numeroCarte);
    }

}
