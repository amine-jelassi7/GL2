public class Voiture extends Vehicule {
    private int nbPlaces;

    public Voiture(String immatriculation, String marque, int nbPlaces) {
        super(immatriculation, marque);
        this.nbPlaces = nbPlaces;
    }

    @Override
    public double calculerCoutLocation(int nbJours) {
        return 80.0 * nbJours;
    }

    @Override
    public String toString() {
        return super.toString() + ", Nombre de places : " + nbPlaces;
    }

    @Override
    public void afficherDetails() {
        System.out.println("Type : Voiture | " + this.toString());
    }
}