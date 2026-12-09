public class Voiture extends Vehicule{

    private int nbPlaces;

    public Voiture (String immatriculation , String marque, int nbPlaces)
    {
        super(immatriculation, marque);
        this.nbPlaces = nbPlaces;
    }

    @Override
    double calculerCoutLocation(int nbJours) {
        return nbJours * 80.0;
    }

    @Override
    void afficherDetails() {
        System.out.println("Voiture");
        System.out.println(this.toString());
    }
}
