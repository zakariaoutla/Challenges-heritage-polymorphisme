package Challenge2;

public class EmployeHoraire extends Employe {
    double heuresTravaillees, tauxHoraire;

    public EmployeHoraire(String nom, double salaireBase, double heuresTravaillees, double tauxHoraire){
        super(nom, salaireBase);
        this.heuresTravaillees = heuresTravaillees;
        this.tauxHoraire = tauxHoraire;
    }

    @Override
    public double calculerSalaire() {
        return getSalaireBase() + heuresTravaillees * tauxHoraire;
    }
}
