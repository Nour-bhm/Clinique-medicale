package classes;

import java.time.LocalDate;
import java.time.Period;

public abstract class Personne {

    private String    id;           
    private String    nom;
    private String    prenom;
    private LocalDate dateNaissance;
    private String    telephone;

    public Personne(String id, String nom, String prenom,
                    LocalDate dateNaissance, String telephone) {
        this.id            = id;
        this.nom           = nom;
        this.prenom        = prenom;
        this.dateNaissance = dateNaissance;
        this.telephone     = telephone;
    }

    public int calculerAge() {
        return Period.between(dateNaissance, LocalDate.now()).getYears();
    }

    public abstract void afficherProfil();

    @Override
    public String toString() {
        return nom + " " + prenom + " (" + calculerAge() + " ans)";
    }

    public String    getIdentifiant()      { return id; }
    public String    getNom()              { return nom; }
    public String    getPrenom()           { return prenom; }
    public LocalDate getDateNaissance()    { return dateNaissance; }
    public String    getTelephone()        { return telephone; }

    public void setNom(String nom)              { this.nom = nom; }
    public void setPrenom(String prenom)        { this.prenom = prenom; }
    public void setTelephone(String telephone)  { this.telephone = telephone; }
}
