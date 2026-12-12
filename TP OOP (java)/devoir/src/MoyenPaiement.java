// MoyenPaiement ne doit jamais etre instanciee directement
// donc la classe devient abstraite
public abstract class MoyenPaiement {
    // titulaire etait public  (attribut expose)
    // donc on met titulaire private (encapsulation)
    private String titulaire;
    private double solde;
    // nbPaiements etait un attribut d instance (chaque objet avait son propre compteur = 1)
    // on le met static pour que le compteur soit partage par tous les objets
    private static int nbPaiements = 0;

    public MoyenPaiement(String titulaire, double solde) {
        this.titulaire = titulaire;
        this.solde = solde;
        nbPaiements++;
    }

    //accesseurs proteges pour que les sous classes utilisent titulaire/solde sans les exposer
    protected String getTitulaire() {
        return titulaire;
    }

    protected double getSolde() {
        return solde;
    }

    protected void setSolde(double solde) {
        this.solde = solde;
    }

    public static int getNbPaiements() {
        return nbPaiements;
    }

    // methode sans corps dans une classe non abstraite
    // donc on declare la methode comme abstraite (chaque moyen calcule ses propres frais)
    public abstract double calculerFrais(double montant);

    // payer() absente du type commun donc pas de polymorphisme (m2.payer impossible)
    // donc on l implemente comme methode abstraite qui peut lever SoldeInsuffisantException
    public abstract void payer(double montant) throws SoldeInsuffisantException;
}
