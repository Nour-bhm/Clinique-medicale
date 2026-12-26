package exception;

public class OrdonnanceInvalideException extends Exception {
    public OrdonnanceInvalideException(String raison) {
        super("Ordonnance invalide : " + raison);
    }
}
