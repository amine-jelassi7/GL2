public abstract class VehiculeUtilitaire extends Vehicule{

    //6- si on essaye de declarer cette class sans le mot abstract elle nous donne une erreur
    // pour corriger il faut soit implementer les methode abstraite , soit de rendre le mot abstract
    protected double chargeMaxKg;

    public VehiculeUtilitaire(String immatriculation , String marque, double chargeMaxKg)
    {
        super(immatriculation, marque);
        this.chargeMaxKg = chargeMaxKg;
    }

    public boolean peutTransporter(double poidsKg)
    {
        return chargeMaxKg >= poidsKg;
    }
}
