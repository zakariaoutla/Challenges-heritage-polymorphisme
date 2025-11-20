package Challenge1;

public class Triangle extends Forme {
    double base, hauteur;

    public Triangle(double base, double hauteur){
        this.base = base;
        this.hauteur = hauteur;
    }

    @Override
    public double calculerAire() {
        return (base*hauteur)/2;
    }
}
