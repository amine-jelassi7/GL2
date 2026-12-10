public class Etagere {
    private static final int CAPACITE_MAX = 2;
    private Livre[] livres;
    private int nbLivres;

    public Etagere() {
        this.livres = new Livre[CAPACITE_MAX];
        this.nbLivres = 0;
    }

    public void ajouteLivre(Livre livre) throws EtagerePleineException {
        if (nbLivres >= CAPACITE_MAX) {
            throw new EtagerePleineException("impossible d ajouter le livre \"" + livre.getTitre() + "\" : l etagere est pleine");
        }
        livres[nbLivres] = livre;
        nbLivres++;
        System.out.println("livre ajoute : " + livre.getTitre());
    }
}
