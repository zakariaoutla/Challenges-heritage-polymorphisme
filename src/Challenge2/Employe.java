package Challenge2;

public abstract class Employe {

   private String nom;
   private double salaireBase;

    public Employe(String nom, double salaireBase){
        this.nom =nom;
        this.salaireBase = salaireBase;
    }

    public String getNom() {
        return nom;
    }

    public void setNom() {
        this.nom = nom;
    }
    public double getSalaireBase(){
        return salaireBase;
    }

    public void setSalaireBase(double salaireBase) {
        this.salaireBase = salaireBase;
    }

    public abstract double calculerSalaire();

    @Override
    public String toString() {
        return "Nome: " + nom + "Saler: "+ calculerSalaire();
    }
}
