package Challenge4;

public abstract class Compte {
    int numero;
    double solde;

    Compte(int numero, double solde){
        this.numero = numero;
        this.solde = solde;
    }

    abstract double verser(double num);

    abstract double retirer(double num);
}
