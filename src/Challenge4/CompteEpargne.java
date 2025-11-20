package Challenge4;

public class CompteEpargne extends Compte {
    double taux;


   public CompteEpargne(int numero, double solde, double taux) {
        super(numero, solde);
        this.taux = taux;
    }



    @Override
    double verser(double num) {
        return solde+=num ;
    }

    @Override
    double retirer(double num) {
        if (solde-num>=0){
            solde-=num;
        }else {
            System.out.println("Invalid solde");
        }

        return solde;
    }

    public void appliquerInteret(){
        double interet = solde * taux/100;
        solde+=interet;
        System.out.println("interet : " +interet +" New sold: "+solde);
    }



}
