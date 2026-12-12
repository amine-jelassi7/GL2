// la classe n herite pas de Exception donc super(message) n'existe pas et elle ne peut pas etre levee (throw)
// on ecrit extends Exception  exception controlee (checked)
public class SoldeInsuffisantException extends Exception {
    public SoldeInsuffisantException(String message) {
        super(message);
    }
}
