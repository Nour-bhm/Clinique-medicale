package classes;

import java.time.LocalDate;

public abstract class PersonnelMedical extends Personne {

    private String    matricule;
    private LocalDate dateEmbauche;
    private double    salaire;

    public PersonnelMedical(String id, String nom, String prenom,
                            LocalDate dn, String tel,
                            String matricule, LocalDate de, double salaire) {
        super(id, nom, prenom, dn, tel);
        this.matricule    = matricule;
        this.dateEmbauche = de;
        setSalaire(salaire);
    }

    public void setSalaire(double salaire) {
        if (salaire >= 0) this.salaire = salaire;
    }

    @Override
    public String toString() {
        return super.toString() + "  Matricule: " + matricule
             + "  Salaire: " + salaire + " DA";
    }

    public String    getMatricule()    { return matricule; }
    public LocalDate getDateEmbauche() { return dateEmbauche; }
    public double    getSalaire()      { return salaire; }
}
