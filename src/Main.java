import Challenge1.Cercle;
import Challenge1.Forme;
import Challenge1.Rectangle;
import Challenge1.Triangle;
import Challenge2.Employe;
import Challenge2.EmployeCommission;
import Challenge2.EmployeHoraire;
import Challenge3.Animal;
import Challenge3.Chat;
import Challenge3.Chien;
import Challenge3.Lion;
import Challenge4.Compte;
import Challenge4.CompteCourant;
import Challenge4.CompteEpargne;
import Challenge5.Paiement;
import Challenge5.PaiementCarte;
import Challenge5.PaiementCash;
import Challenge5.PaiementVirement;
import Challenge6.Camion;
import Challenge6.Moto;
import Challenge6.Vehicule;
import Challenge6.Voiture;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //Challenge 1 — Formes Géométriques
        System.out.println("//Challenge 1 — Formes Géométriques");
      Forme ce = new Cercle(4);
        System.out.println("Resulte Challenge1.Cercle: "+ ce.calculerAire());
      Forme re = new Rectangle(3, 7);
        System.out.println("Resulte Challenge1.Rectangle: "+ re.calculerAire());
      Forme tr = new Triangle(4, 8);
        System.out.println("Resulte Challenge1.Triangle: "+ tr.calculerAire());
        System.out.println("==============================================");


        //Challenge 2 — Employés et Salaires
        System.out.println("//Challenge 2 — Employés et Salaires");
        Employe emp1 = new EmployeHoraire("Zakaria", 5000, 2, 10);
        System.out.println("nome : "+emp1.getNom()+ " Saler: "+emp1.calculerSalaire());
        Employe emp2 = new EmployeCommission("Zakaria", 5000, 10, 40);
        System.out.println("nome : "+emp1.getNom()+" Saler: "+emp2.calculerSalaire());
        System.out.println("==============================================");

        //Challenge 3 — Animaux et Sons
        System.out.println("//Challenge 3 — Animaux et Sons");
        List<Animal> animals = new ArrayList<>();
        animals.add(new Chien("reko"));
        animals.add(new Chat("reko"));
        animals.add(new Lion("l3arndas"));
        for(Animal a : animals){
            a.faireSon();
        }
        System.out.println("==============================================");

        //Challenge 4 — Banque : Comptes
        System.out.println("//Challenge 4 — Banque : Comptes");
         Compte co = new CompteCourant(344436566,5000);
         Compte ep = new CompteEpargne(387463347, 6000, 10);
         ((CompteCourant) co).retirer(1000);
         ((CompteEpargne) ep).appliquerInteret();
        System.out.println("==============================================");

        //Challenge 5 — Paiement : Polymorphisme
        System.out.println("//Challenge 5 — Paiement : Polymorphisme");
        Paiement p1 = new PaiementCarte("4937-2420-2470-8756");
        Paiement p2 = new PaiementCash();
        Paiement p3 = new PaiementVirement("DE45500202007613433994");
        p1.effectuerPaiement(200);
        p2.effectuerPaiement(50);
        p3.effectuerPaiement(1000);
        System.out.println("==============================================");

        //Challenge 6 — Transport : Véhicules
        System.out.println("//Challenge 6 — Transport : Véhicules");
        Vehicule v1 = new Voiture("Mercedes","Benz" );
        Vehicule m1 = new Moto("Yamaha", "YZF-R15");
        Vehicule c1 = new Camion("bedford", "TJ");
        v1.demarrer();
        m1.demarrer();
        c1.demarrer();
        System.out.println("==============================================");


    }

}