import exception.*;
import gestion.CliniqueMedicale;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import classes.*;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FMT =
        DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter DT_FMT =
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private static CliniqueMedicale clinique;

    public static void main(String[] args) {
        clinique = new CliniqueMedicale("Clinique El Shifa");

        int choix;
        do {
            afficherMenu();
            choix = lireInt("  Votre choix : ");
            switch (choix) {
                case 1  -> menuPatients();
                case 2  -> menuPersonnel();
                case 3  -> menuConsultations();
                case 4  -> menuOrdonnances();
                case 5  -> menuRecherche();
                case 6  -> clinique.afficherTableauDeBord();
                case 0  -> System.out.println("\n  Au revoir !\n");
                default -> System.out.println("  ✖ Option invalide.");
            }
        } while (choix != 0);
        sc.close();
    }

    private static void afficherMenu() {
        System.out.println();
        System.out.println("        CLINIQUE - MENU PRINCIPAL         ");
        System.out.println("  1. Gestion des patients                 ");
        System.out.println("  2. Gestion du personnel medical         ");
        System.out.println("  3. Consultations                        ");
        System.out.println("  4. Ordonnances                          ");
        System.out.println("  5. Recherche                            ");
        System.out.println("  6. Tableau de bord                      ");
        System.out.println("  0. Quitter                              ");
    }

    //  1. PATIENTS
    private static void menuPatients() {
        System.out.println("\n  PATIENTS ");
        System.out.println("  1. Enregistrer un nouveau patient");
        System.out.println("  2. Consulter le dossier d'un patient");
        System.out.println("  3. Ajouter un antécédent médical");
        System.out.println("  4. Afficher tous les patients");
        int c = lireInt("  Choix : ");
        switch (c) {
            case 1 -> saisirPatient();
            case 2 -> consulterDossier();
            case 3 -> ajouterAntecedent();
            case 4 -> clinique.afficherTousLesPatients();
            default -> System.out.println("   Option invalide.");
        }
    }

    private static void saisirPatient() {
        System.out.println("\n   Nouveau patient ");
        String    id     = lireString("  Identifiant (ex: P004)               : ");
        String    nom    = lireString("  Nom                                  : ");
        String    prenom = lireString("  Prénom                               : ");
        LocalDate ddn    = lireDate  ("  Date de naissance (jj/mm/aaaa)       : ");
        String    tel    = lireString("  Téléphone                            : ");
        String    nss    = lireString("  N° Sécurité Sociale                  : ");
        String    groupe = lireString("  Groupe sanguin (A+/A-/B+/B-/O+/O-/AB+/AB-) : ");
        try {
            clinique.enregistrerPatient(new Patient(id, nom, prenom, ddn, tel, nss, groupe));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✖ " + e.getMessage());
        }
    }

    private static void consulterDossier() {
        String id = lireString("  Identifiant du patient : ");
        try {
            clinique.trouverPatient(id).afficherDossier();
        } catch (PatientInexistantException e) {
            System.out.println("  ✖ " + e.getMessage());
        }
    }

    private static void ajouterAntecedent() {
        String id = lireString("  Identifiant du patient : ");
        try {
            Patient p   = clinique.trouverPatient(id);
            String  ant = lireString("  Antécédent médical : ");
            p.ajouterAntecedent(ant);
            System.out.println("  Antécédent ajouté.");
        } catch (PatientInexistantException e) {
            System.out.println("  " + e.getMessage());
        }
    }

    //  2. PERSONNEL
    
    private static void menuPersonnel() {
        System.out.println("\n PERSONNEL MEDICAL ");
        System.out.println("  1. Ajouter un médecin");
        System.out.println("  2. Ajouter un infirmier");
        System.out.println("  3. Afficher tout le personnel (polymorphisme)");
        System.out.println("  4. Afficher uniquement les médecins");
        int c = lireInt("  Choix : ");
        switch (c) {
            case 1 -> saisirMedecin();
            case 2 -> saisirInfirmier();
            case 3 -> clinique.afficherToutLePersonnel();
            case 4 -> clinique.afficherTousLesMedecins();
            default -> System.out.println("  Option invalide.");
        }
    }

    private static void saisirMedecin() {
        System.out.println("\n   Nouveau médecin ");
        String    id      = lireString("  Identifiant (ex: M003)         : ");
        String    nom     = lireString("  Nom                            : ");
        String    prenom  = lireString("  Prénom                         : ");
        LocalDate ddn     = lireDate  ("  Date de naissance (jj/mm/aaaa) : ");
        String    tel     = lireString("  Téléphone                      : ");
        String    mat     = lireString("  Matricule                      : ");
        LocalDate emb     = lireDate  ("  Date d'embauche (jj/mm/aaaa)   : ");
        double    salaire = lireDouble("  Salaire (DA)                   : ");
        String    spec    = lireString("  Spécialité                     : ");
        String    ordre   = lireString("  N° Ordre                       : ");
        double    tarif   = lireDouble("  Tarif consultation (DA)        : ");
        try {
            clinique.ajouterMedecin(
                new Medecin(id, nom, prenom, ddn, tel, mat, emb, salaire, spec, ordre, tarif));
        } catch (IllegalArgumentException e) {
            System.out.println("  " + e.getMessage());
        }
    }

    private static void saisirInfirmier() {
        System.out.println("\n   Nouvel infirmier ");
        String    id      = lireString("  Identifiant (ex: I003)         : ");
        String    nom     = lireString("  Nom                            : ");
        String    prenom  = lireString("  Prénom                         : ");
        LocalDate ddn     = lireDate  ("  Date de naissance (jj/mm/aaaa) : ");
        String    tel     = lireString("  Téléphone                      : ");
        String    mat     = lireString("  Matricule                      : ");
        LocalDate emb     = lireDate  ("  Date d'embauche (jj/mm/aaaa)   : ");
        double    salaire = lireDouble("  Salaire (DA)                   : ");
        String    service = lireString("  Service (urgences, pédiatrie…) : ");
        String    grade   = lireString("  Grade                          : ");
        try {
            clinique.ajouterInfirmier(
                new Infirmier(id, nom, prenom, ddn, tel, mat, emb, salaire, service, grade));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✖ " + e.getMessage());
        }
    }

    //  3. CONSULTATIONS
    private static void menuConsultations() {
        System.out.println("\n CONSULTATIONS ");
        System.out.println("  1. Créer une nouvelle consultation");
        System.out.println("  2. Afficher toutes les consultations");
        int c = lireInt("  Choix : ");
        switch (c) {
            case 1 -> creerConsultation();
            case 2 -> {
                if (clinique.getConsultations().isEmpty())
                    System.out.println("  (Aucune consultation enregistrée.)");
                else
                    for (Consultation x : clinique.getConsultations()) x.afficher();
            }
            default -> System.out.println("   Option invalide.");
        }
    }

    private static void creerConsultation() {
        System.out.println("\n   Nouvelle consultation ");
        System.out.println("  Patients :");
        for (Patient p : clinique.getPatients())
            System.out.println("    " + p.getIdentifiant() + " — " + p.getPrenom() + " " + p.getNom());
        String idP = lireString("  ID patient                        : ");

        System.out.println("  Médecins :");
        for (Medecin m : clinique.getMedecins())
            System.out.println("    " + m.getIdentifiant() + " — Dr " + m.getPrenom() + " " + m.getNom()
                             + " (" + m.getSpecialite() + ")");
        String idM = lireString("  ID médecin                        : ");

        LocalDateTime dt    = lireDateHeure("  Date/heure (jj/mm/aaaa HH:mm)    : ");
        String        diag  = lireString   ("  Diagnostic                        : ");
        String        notes = lireString   ("  Notes cliniques (Entrée=aucune)   : ");
        try {
            clinique.creerConsultation(idP, idM, dt, diag, notes);
        } catch (PatientInexistantException | MedecinIndisponibleException |
                 IllegalArgumentException e) {
            System.out.println("  ✖ " + e.getMessage());
        }
    }

    //  4. ORDONNANCES
    private static void menuOrdonnances() {
        System.out.println("\n ORDONNANCES ");
        System.out.println("  1. Créer une ordonnance pour une consultation");
        System.out.println("  2. Ajouter un médicament à une ordonnance");
        int c = lireInt("  Choix : ");
        switch (c) {
            case 1 -> creerOrdonnance();
            case 2 -> ajouterMedicament();
            default -> System.out.println("  ✖ Option invalide.");
        }
    }

    private static void creerOrdonnance() {
        System.out.println("  Consultations :");
        for (Consultation c : clinique.getConsultations())
            System.out.println("    " + c.getIdConsultation() + " — " + c);
        String idC = lireString("  ID consultation (ex: CONS-1) : ");
        try {
            clinique.creerOrdonnance(idC);
        } catch (OrdonnanceInvalideException e) {
            System.out.println("  " + e.getMessage());
        }
    }

    private static void ajouterMedicament() {
        String idC = lireString("  ID consultation (ex: CONS-1) : ");
        Consultation cons = null;
        for (Consultation c : clinique.getConsultations())
            if (c.getIdConsultation().equalsIgnoreCase(idC)) { cons = c; break; }

        if (cons == null) { System.out.println("   Consultation introuvable."); return; }
        if (cons.getOrdonnance() == null) {
            System.out.println("   Aucune ordonnance — créez-en une d'abord (menu 4→1).");
            return;
        }

        System.out.println("\n   Nouveau medicament ");
        String nom    = lireString("  Nom                : ");
        String dosage = lireString("  Dosage             : ");
        int    duree  = lireInt   ("  Duree (jours)      : ");
        String ci     = lireString("  Contre-indications : ");

        cons.getOrdonnance().ajouterMedicament(new Medicament(nom, dosage, duree, ci));
        System.out.println("   Médicament ajouté.");
    }

    //  5. RECHERCHE

    private static void menuRecherche() {
        System.out.println("\n RECHERCHE ");
        System.out.println("  1. Consultations par patient");
        System.out.println("  2. Consultations par médecin");
        int c = lireInt("  Choix : ");
        switch (c) {
            case 1 -> clinique.afficherConsultationsParPatient(lireString("  ID patient : "));
            case 2 -> clinique.afficherConsultationsParMedecin(lireString("  ID médecin : "));
            default -> System.out.println("  Option invalide.");
        }
    }

    //  HELPERS DE SAISIE
    private static String lireString(String invite) {
        System.out.print(invite);
        return sc.nextLine().trim();
    }
    private static int lireInt(String invite) {
        while (true) {
            System.out.print(invite);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("   Entrez un entier."); }
        }
    }
    private static double lireDouble(String invite) {
        while (true) {
            System.out.print(invite);
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("   Entrez un nombre."); }
        }
    }
    private static LocalDate lireDate(String invite) {
        while (true) {
            System.out.print(invite);
            try { return LocalDate.parse(sc.nextLine().trim(), DATE_FMT); }
            catch (DateTimeParseException e) { System.out.println("   Format : jj/mm/aaaa"); }
        }
    }
    private static LocalDateTime lireDateHeure(String invite) {
        while (true) {
            System.out.print(invite);
            try { return LocalDateTime.parse(sc.nextLine().trim(), DT_FMT); }
            catch (DateTimeParseException e) { System.out.println("   Format : jj/mm/aaaa HH:mm"); }
        }
    }
}
