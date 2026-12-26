package classes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Consultation {

    private static int compteur = 1;

    private String        idConsultation;
    private Patient       patient;
    private Medecin       medecin;
    private LocalDateTime date;      
    private String        diagnostic;
    private String        notes;
    private String        statut;
    private Ordonnance    ordonnance;

    private static final DateTimeFormatter FMT =
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public Consultation(Patient p, Medecin m, LocalDateTime d, String diag) {
        this(p, m, d, diag, "");
    }

    public Consultation(Patient p, Medecin m, LocalDateTime d, String diag, String notes) {
        this.idConsultation = "CONS-" + compteur++;
        this.patient        = p;
        this.medecin        = m;
        this.date           = d;
        this.diagnostic     = diag;
        this.notes          = notes;
        this.statut         = "PLANIFIÉE";
    }

    public void afficher() {
        System.out.println("-----" + idConsultation + "------");
        System.out.println("  Patient    : " + patient.getPrenom() + " " + patient.getNom());
        System.out.println("   Médecin    : Dr " + medecin.getPrenom() + " " + medecin.getNom()
                         + " (" + medecin.getSpecialite() + ")");
        System.out.println("   Date/Heure : " + date.format(FMT));
        System.out.println("   Diagnostic : " + diagnostic);
        if (notes != null && !notes.isBlank())
            System.out.println("   Notes      : " + notes);
        System.out.println("   Statut     : " + statut);
        if (ordonnance != null) ordonnance.afficher();
    }

    @Override
    public String toString() {
        return idConsultation + " | " + patient.getNom()
             + "  Dr " + medecin.getNom()
             + "  " + date.format(FMT)
             + " | " + statut;
    }

    public String        getIdConsultation() { return idConsultation; }
    public Patient       getPatient()        { return patient; }
    public Medecin       getMedecin()        { return medecin; }
    public LocalDateTime getDateHeure()      { return date; }
    public String        getDiagnostic()     { return diagnostic; }
    public String        getNotes()          { return notes; }
    public String        getStatut()         { return statut; }
    public Ordonnance    getOrdonnance()     { return ordonnance; }

    public void setStatut(String statut)      { this.statut = statut; }
    public void setOrdonnance(Ordonnance o)   { this.ordonnance = o; }
    public void setDiagnostic(String d)       { this.diagnostic = d; }
}
