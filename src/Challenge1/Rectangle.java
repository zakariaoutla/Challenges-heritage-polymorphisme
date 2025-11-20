package Challenge1;

public class Rectangle extends Forme {
    double largeur, hauteur;

    public Rectangle(double largeur, double hauteur ){
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    @Override
    public double calculerAire() {
        return largeur * hauteur;
    }
}
