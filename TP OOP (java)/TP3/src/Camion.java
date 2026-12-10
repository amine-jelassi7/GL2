public class Camion extends VehiculeUtilitaire{
    public Camion(String immatriculation , String marque, double chargeMaxKg)
    {
        super(immatriculation, marque, chargeMaxKg);
    }

    @Override
    double calculerCoutLocation(int nbJours) {
        return (120 + 0.05 * chargeMaxKg) * nbJours;
    }

    @Override
    public String toString() {
        return super.toString() + ", Charge max : " + chargeMaxKg + " kg";
    }

    @Override
    public void afficherDetails() {
        System.out.println("Type : Camion | " + this.toString());
    }

    //7- puique VehiculeUtilitaire est abstraite et n'implemente pas calculerCoutLocation et afficherDetails
    // la classe Camion doit oblogatoirement les redefinir

}
