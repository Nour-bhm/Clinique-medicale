package classes;

import java.time.LocalDate;

public class Infirmier extends PersonnelMedical {

    private String service;
    private String grade;

    public Infirmier(String id, String nom, String prenom, LocalDate dn, String tel,
                     String matricule, LocalDate de, double salaire,
                     String service, String grade) {
        super(id, nom, prenom, dn, tel, matricule, de, salaire);
        this.service = service;
        this.grade   = grade;
    }

    @Override
    public void afficherProfil() {
        System.out.println("  [INFIRMIER] " + getPrenom() + " " + getNom());
        System.out.println("  Service : " + service);
        System.out.println("  Grade   : " + grade);
        System.out.println("  Âge     : " + calculerAge() + " ans");
    }

    @Override
    public String toString() {
        return super.toString() + " Service: " + service + " Grade: " + grade;
    }

    public String getService() { return service; }
    public String getGrade()   { return grade; }
    public void setService(String service) { this.service = service; }
    public void setGrade(String grade)     { this.grade = grade; }
}
