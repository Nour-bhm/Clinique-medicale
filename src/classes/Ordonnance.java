package classes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Ordonnance {

    private static int compteur = 1;

    private String              idOrdonnance;
    private Consultation        consultation;
    private LocalDate           dateEmission;
    private ArrayList<Medicament> meds = new ArrayList<>();

    public Ordonnance(Consultation c) {
        this.idOrdonnance = "ORD-" + compteur++;
        this.consultation = c;
        this.dateEmission = LocalDate.now();
    }

    public void ajouterMedicament(Medicament m) {
        meds.add(m);
    }

    public void afficher() {
        System.out.println("  Ordonnance " + idOrdonnance + " (" + dateEmission + ")");
        if (meds.isEmpty())
            System.out.println("  (aucun médicament)");
        else
            for (Medicament m : meds)
                System.out.println("  │    • " + m);
    }

    @Override
    public String toString() {
        return "Ordonnance " + idOrdonnance + " : " + meds;  
    }

    public String              getIdOrdonnance() { return idOrdonnance; }
    public Consultation        getConsultation() { return consultation; }
    public LocalDate           getDateEmission() { return dateEmission; }
    public List<Medicament>    getMeds()         { return meds; }
}
