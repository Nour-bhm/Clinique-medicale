package exception;

public class MedecinIndisponibleException extends Exception {
    public MedecinIndisponibleException(String nomMedecin, String dateHeure) {
        super("Dr " + nomMedecin + " est deja occupe le " + dateHeure + " (creneau 1h).");
    }
}
