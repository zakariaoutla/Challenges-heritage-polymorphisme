package Challenge5;

public class PaiementVirement extends Paiement {

    String comp;

    public PaiementVirement(String comp) {
        this.comp = comp;
    }

    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement de " + montant + "  effectué par VIREMENT vers le compte : " + comp);
    }
}
