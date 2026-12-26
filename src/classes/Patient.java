package classes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Patient extends Personne {

    private String       numSecu;
    private String       groupeSanguin;
    private List<String> antecedents = new ArrayList<>();

    private static final List<String> GROUPES_VALIDES =
        List.of("A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-");

    public Patient(String id, String nom, String prenom, LocalDate dateNaissance, String tel,
                   String numSecu, String groupeSanguin) {
        super(id, nom, prenom, dateNaissance, tel);
        this.numSecu = numSecu;
        setGroupeSanguin(groupeSanguin);
    }

    public void setGroupeSanguin(String groupe) {
        if (!GROUPES_VALIDES.contains(groupe))
            throw new IllegalArgumentException(
                "Groupe sanguin invalide. Valeurs acceptées : " + GROUPES_VALIDES);
        this.groupeSanguin = groupe;
    }

    public void ajouterAntecedent(String a) {
        antecedents.add(a);
    }

    public void afficherDossier() {
        System.out.println("      DOSSIER MEDICAL DU PATIENT      ");
        afficherProfil();
        System.out.println("  Groupe sanguin : " + groupeSanguin);
        System.out.println("  Antecedents    : " + antecedents);
    }

    @Override
    public void afficherProfil() {
        System.out.println("  [PATIENT] " + getPrenom() + " " + getNom());
        System.out.println("  ID      : " + getIdentifiant());
        System.out.println("  Âge     : " + calculerAge() + " ans");
        System.out.println("  Groupe  : " + groupeSanguin);
        System.out.println("  Tél     : " + getTelephone());
    }

    @Override
    public String toString() {
        return super.toString() + "  Groupe: " + groupeSanguin;
    }

    public String       getNumSecu()       { return numSecu; }
    public String       getGroupeSanguin() { return groupeSanguin; }
    public List<String> getAntecedents()   { return antecedents; }
}
