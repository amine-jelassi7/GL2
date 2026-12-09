public abstract class Vehicule {
    protected String immatriculation;
    protected String marque;

    static int nbVehicule;
    public Vehicule(String immatriculation, String marque)
    {
        this.immatriculation = immatriculation;
        this.marque = marque;
        nbVehicule++;
    }
    public String toString()
    {
        return "[" + immatriculation + "] ,[" + marque +"]";
    }

    abstract double calculerCoutLocation(int nbJours);
    abstract void afficherDetails();
}
