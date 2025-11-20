package Challenge4;

public class CompteCourant extends Compte {
   public CompteCourant(int numero, double solde){
        super(numero, solde);

    }


    @Override
    double verser(double num) {
        return solde+=num ;
    }

    @Override
    public double retirer(double num) {
        if (solde<num){
            System.out.println("Invalid sold");
        }else{
            return solde-=num;
        }

        return solde;
    }


}
