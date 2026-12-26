package exception;

public class PatientInexistantException extends Exception {
    public PatientInexistantException(String id) {
        super("Aucun patient trouve avec l'identifiant : " + id);
    }
}
