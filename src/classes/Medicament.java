package classes;


public class Medicament {

    private String nom;
    private String dosage;
    private int    dureeTraitement;  
    private String contreIndications;

    public Medicament(String nom, String dosage, int dureeTraitement, String contreIndications) {
        this.nom               = nom;
        this.dosage            = dosage;
        this.dureeTraitement   = dureeTraitement;
        this.contreIndications = contreIndications;
    }

    @Override
    public String toString() {
        return nom + " [" + dosage + "] — " + dureeTraitement + " jour(s)"
             + (contreIndications == null || contreIndications.isBlank()
                ? "" : "  CI: " + contreIndications);
    }

    public String getNom()               { return nom; }
    public String getDosage()            { return dosage; }
    public int    getDureeTraitement()   { return dureeTraitement; }
    public String getContreIndications() { return contreIndications; }
}
