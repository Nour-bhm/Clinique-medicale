package gestion;

import exception.*;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import classes.*;

public class CliniqueMedicale {

    private String             nom;
    private List<Patient>      patients;
    private List<Medecin>      medecins;
    private List<Infirmier>    infirmiers;
    private List<Consultation> consultations;

    private static final DateTimeFormatter FMT =
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public CliniqueMedicale(String nom) {
        this.nom           = nom;
        this.patients      = new ArrayList<>();
        this.medecins      = new ArrayList<>();
        this.infirmiers    = new ArrayList<>();
        this.consultations = new ArrayList<>();
    }
    //  PATIENTS

    public void enregistrerPatient(Patient p) {
        patients.add(p);
        System.out.println("   Patient enregistré : " + p.getPrenom() + " " + p.getNom());
    }

    public Patient trouverPatient(String id) throws PatientInexistantException {
        for (Patient p : patients)
            if (p.getIdentifiant().equalsIgnoreCase(id)) return p;
        throw new PatientInexistantException(id);
    }

    public void afficherTousLesPatients() {
        if (patients.isEmpty()) { System.out.println("  (Aucun patient.)"); return; }
        System.out.println("\n Liste des patients ");
        for (Patient p : patients) System.out.println("  " + p);
    }

    //  MÉDECINS

    public void ajouterMedecin(Medecin m) {
        medecins.add(m);
        System.out.println("   Médecin ajouté : Dr " + m.getPrenom() + " " + m.getNom());
    }

    public Medecin trouverMedecin(String id) {
        for (Medecin m : medecins)
            if (m.getIdentifiant().equalsIgnoreCase(id)) return m;
        return null;
    }

    public void afficherTousLesMedecins() {
        if (medecins.isEmpty()) { System.out.println("  (Aucun médecin.)"); return; }
        System.out.println("\n Liste des médecins");
        for (Medecin m : medecins) {
            m.afficherProfil();
        }
    }

    //  INFIRMIERS

    public void ajouterInfirmier(Infirmier i) {
        infirmiers.add(i);
        System.out.println("   Infirmier ajouté : " + i.getPrenom() + " " + i.getNom());
    }

    public void afficherToutLePersonnel() {
        System.out.println("\n Tout le personnel ");
        List<Personne> personnel = new ArrayList<>();
        personnel.addAll(medecins);
        personnel.addAll(infirmiers);
        if (personnel.isEmpty()) { System.out.println("  (Aucun personnel.)"); return; }
        for (Personne p : personnel) {
            p.afficherProfil();
            }
    }

    //  CONSULTATIONS

    public Consultation creerConsultation(String idPatient, String idMedecin,
                                          LocalDateTime dateHeure,
                                          String diagnostic, String notes)
            throws PatientInexistantException, MedecinIndisponibleException {

        Patient patient = trouverPatient(idPatient);
        Medecin medecin = trouverMedecin(idMedecin);
        if (medecin == null)
            throw new IllegalArgumentException("Médecin introuvable : " + idMedecin);

        // Vérifier disponibilité (créneau d'1 heure)
        for (Consultation c : consultations) {
            if (c.getMedecin().getIdentifiant().equals(idMedecin)
                    && !c.getStatut().equals("ANNULEE")) {
                long diff = Math.abs(
                    Duration.between(c.getDateHeure(), dateHeure).toMinutes());
                if (diff < 60)
                    throw new MedecinIndisponibleException(
                        medecin.getNom(), dateHeure.format(FMT));
            }
        }

        Consultation c = (notes == null || notes.isBlank())
            ? new Consultation(patient, medecin, dateHeure, diagnostic)
            : new Consultation(patient, medecin, dateHeure, diagnostic, notes);

        consultations.add(c);
        System.out.println("   Consultation creee : " + c.getIdConsultation());
        return c;
    }

    public Ordonnance creerOrdonnance(String idConsultation)
            throws OrdonnanceInvalideException {

        Consultation cible = null;
        for (Consultation c : consultations)
            if (c.getIdConsultation().equalsIgnoreCase(idConsultation)) { cible = c; break; }

        if (cible == null)
            throw new OrdonnanceInvalideException("consultation introuvable : " + idConsultation);
        if (cible.getDiagnostic().isBlank())
            throw new OrdonnanceInvalideException("le diagnostic est absent.");
        if (cible.getOrdonnance() != null) {
            System.out.println("  Ordonnance deja existante : " + cible.getOrdonnance().getIdOrdonnance());
            return cible.getOrdonnance();
        }

        Ordonnance o = new Ordonnance(cible);
        cible.setOrdonnance(o);
        System.out.println("   Ordonnance creee : " + o.getIdOrdonnance());
        return o;
    }

    public void afficherConsultationsParPatient(String idPatient) {
        System.out.println("\n --- Consultations du patient " + idPatient + " ----");
        boolean found = false;
        for (Consultation c : consultations)
            if (c.getPatient().getIdentifiant().equalsIgnoreCase(idPatient)) {
                c.afficher(); found = true;
            }
        if (!found) System.out.println("  (Aucune consultation.)");
    }

    public void afficherConsultationsParMedecin(String idMedecin) {
        System.out.println("\n---Consultations du Dr " + idMedecin + "----");
        boolean found = false;
        for (Consultation c : consultations)
            if (c.getMedecin().getIdentifiant().equalsIgnoreCase(idMedecin)) {
                c.afficher(); found = true;
            }
        if (!found) System.out.println("  (Aucune consultation.)");
    }


    public void afficherTableauDeBord() {
        double revenuJour = 0;
        for (Consultation c : consultations)
            if (c.getDateHeure().toLocalDate().equals(LocalDate.now())
                    && c.getStatut().equals("TERMINEE"))
                revenuJour += c.getMedecin().getTarifConsultation();

        System.out.printf ("  TABLEAU DE BORD — %-22s %n", nom);
        System.out.printf ("  Patients        : %-22d %n", patients.size());
        System.out.printf ("  Médecins        : %-22d %n", medecins.size());
        System.out.printf ("  Infirmiers      : %-22d %n", infirmiers.size());
        System.out.printf ("  Consultations   : %-22d %n", consultations.size());
        System.out.printf ("  Revenus du jour : %-18.0f DA %n", revenuJour);
    }

    public String             getNom()           { return nom; }
    public List<Patient>      getPatients()      { return patients; }
    public List<Medecin>      getMedecins()      { return medecins; }
    public List<Infirmier>    getInfirmiers()    { return infirmiers; }
    public List<Consultation> getConsultations() { return consultations; }
}
