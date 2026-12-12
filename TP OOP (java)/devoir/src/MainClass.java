public class MainClass {
    public static void main(String[] args) {
        // la classe MoyenPaiement est abstraite donc elle ne peut pas etre instansie
        // donc on fait instancier des sous classe concrete : Portefeuille et CarteBancaire
        MoyenPaiement m1 = new Portefeuille("Sami", 500);
        MoyenPaiement m2 = new CarteBancaire("Lina", 300, 200);
        // une interface ne peut pas etre instancier
        //donc la reference Remboursable designe un objet CarteBancaire (polymorphisme)
        Remboursable r = (CarteBancaire) m2;

        System.out.println("Nombre de moyens de paiement crees : " + MoyenPaiement.getNbPaiements());

        try {
            m1.payer(100);
            System.out.println("Paiement portefeuille OK, frais : " + m1.calculerFrais(100));
            m2.payer(150);
            System.out.println("Paiement carte OK, frais : " + m2.calculerFrais(150));
            // rembourser() n existe pas dans MoyenPaiement
            // donc on l appel via la reference de type Remboursable
            r.rembourser(50);
            r.afficherRecu();
            m2.payer(250); // depasse le plafond alors SoldeInsuffisantException
            // catch(Exception) placé avant catch(SoldeInsuffisantException) donc il s agit de bloc inatteignable
            // donc l exception la plus specifique est capturee en premier
        } catch (SoldeInsuffisantException e) {
            System.out.println("Solde insuffisant : " + e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
