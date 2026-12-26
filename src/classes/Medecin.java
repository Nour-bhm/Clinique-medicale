package classes;

import java.time.LocalDate;

public class Medecin extends PersonnelMedical {

    private String specialite;
    private String numOrdre;
    private double tarif;

    public Medecin(String id, String nom, String prenom, LocalDate dn, String tel,
                   String matricule, LocalDate de, double salaire,
                   String specialite, String numOrdre, double tarif) {
        super(id, nom, prenom, dn, tel, matricule, de, salaire);
        this.specialite = specialite;
        this.numOrdre   = numOrdre;
        setTarif(tarif);
    }

    public void setTarif(double tarif) {
        if (tarif > 0) this.tarif = tarif;
        else throw new IllegalArgumentException("Le tarif doit être > 0.");
    }

    @Override
    public void afficherProfil() {
        System.out.println("  [MEDECIN] Dr " + getPrenom() + " " + getNom());
        System.out.println("  Spécialité  : " + specialite);
        System.out.println("  N° Ordre    : " + numOrdre);
        System.out.println("  Tarif       : " + tarif + " DA");
        System.out.println("  Âge         : " + calculerAge() + " ans");
    }

    @Override
    public String toString() {
        return "Medecin{" + super.toString()
             + " " + specialite + " Tarif: " + tarif + " DA}";
    }

    public String getSpecialite()        { return specialite; }
    public String getNumOrdre()          { return numOrdre; }
    public double getTarifConsultation() { return tarif; }  
}
