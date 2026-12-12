public class CarteBancaire extends MoyenPaiement implements Remboursable {
    private double plafond;

    public CarteBancaire(String titulaire, double solde, double plafond) {
        // pas d appel explicite a super() alors que MoyenPaiement n a pas de constructeur sans argument
        // donc on appel super(titulaire, solde) en premiere instruction
        super(titulaire, solde);
        this.plafond = plafond;
    }

    // visibilite par default reduit la visibilite public de la methode heritee
    // donc on implimente methode redifinie en public avec @Override
    @Override
    public double calculerFrais(double montant) {
        return montant * 0.02;
    }

    // SoldeInsuffisantException est controlee donc le keyword throws est obligatoire
    // solde et titulaire sont private dans MoyenPaiement donc on les accede via getSolde()/getTitulaire()/setSolde()
    // la condition ignore les frais  (refus si montant > plafond ou montant + frais > solde)
    @Override
    public void payer(double montant) throws SoldeInsuffisantException {
        double frais = calculerFrais(montant);
        if (montant > plafond || montant + frais > getSolde()) {
            throw new SoldeInsuffisantException("Paiement refuse : " + getTitulaire());
        }
        setSolde(getSolde() - montant - frais);
    }

    // CarteBancaire implemente Remboursable sans implementer rembourser()
    // donc on doit l implementer : remboursement de montant * TAUX_REMBOURSEMENT
    @Override
    public void rembourser(double montant) {
        setSolde(getSolde() + montant * TAUX_REMBOURSEMENT);
        System.out.println("Remboursement : " + montant * TAUX_REMBOURSEMENT + " -> solde de " + getTitulaire() + " : " + getSolde());
    }
}
