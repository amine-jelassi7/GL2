public interface Remboursable {
    // toute les attribut de interface sont par defaut public static final
    double TAUX_REMBOURSEMENT = 0.9;

    // methode abstraite de l interface avec un corps
    // on ecrit rembourser comme une fonction abstraite sans corps  implemente par CarteBancaire
    void rembourser(double montant);

    // afficherRecu doit etre une methode d affichage generique
    // methode default pour toutes les classes remboursable
    default void afficherRecu() {
        System.out.println("Recu de remboursement (taux : " + TAUX_REMBOURSEMENT + ")");
    }
}
