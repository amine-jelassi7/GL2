public class Rectangle implements Forme{

    private double longueur;
    private double largeur;

    public Rectangle(double longueur, double largeur)
    {
        this.largeur = largeur;
        this.longueur = longueur;
    }

    @Override
    public double surface() {
        return largeur * longueur;
    }

    @Override
    public double perimetre() {
        return (longueur+largeur)*2;
    }
    //2 - si on supprime public le compilateur donne un erreur car les methodes d une interface sont par defaut public
    //on ne peut pas les heriter de l interface puis les donner des modificateur moins comme private, protected ou default


}
