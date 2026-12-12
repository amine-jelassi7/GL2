// "implements MoyenPaiement" alors que MoyenPaiement est une classe
// donc on la remplace par "extends MoyenPaiement"
// Portefeuille implemente Remboursable alors que seule la carte bancaire est remboursable
// donc on supprime  "implements Remboursable" et on supprime la methode rembourser()
public class Portefeuille extends MoyenPaiement {

    // constructeur absent et le constructeur par defaut ne peut pas appeler super()
    // donc on ecrit un constructeur qui appelle super(titulaire, solde)
    public Portefeuille(String titulaire, double solde) {
        super(titulaire, solde);
    }

    // la methode abstraite calculerFrais() n est pas implementee
    // et puiqsque le portefeuille est sans frais donc retourne 0
    @Override
    public double calculerFrais(double montant) {
        return 0;
    }

    // throws SoldeInsuffisantException" manquant (exception controlee)
    // solde et titulaire sont private donc on les accede via getSolde()/getTitulaire()/setSolde()
    @Override
    public void payer(double montant) throws SoldeInsuffisantException {
        if (montant > getSolde()) {
            throw new SoldeInsuffisantException("Paiement refuse : " + getTitulaire());
        }
        setSolde(getSolde() - montant);
    }
}
