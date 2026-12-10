public class Moto extends Vehicule {

    private int cylindres;

    public Moto(String immatriculation, String marque, int cylindres) {
        super(immatriculation, marque);
        this.cylindres = cylindres;
    }

    @Override
    double calculerCoutLocation(int nbJours) {
        return nbJours * 50.0;
    }

    @Override
    public String toString() {
        return super.toString() + ", Cylindres : " + cylindres + " cm3";
    }

    //5-si on met cette methode en commentaire le compilateur affiche un message d'erreur disant qu'il sagit d'une methode abstraite
    //que toute classe fille doit implementer si elle herite de vehicule (Moto est incomplete si elle n'implemente pas toute methode abstraite dans Vehicule)
    //Solution1 : implementer la methode (sans la commenter)
    //Solution 2: rendre la methode afficherDetails dans la classe mere concrete
    @Override
    public void afficherDetails() {
        System.out.println("Type : Moto | " + this.toString());
    }
}
