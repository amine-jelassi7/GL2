public abstract class Vehicule {
    protected String immatriculation;
    protected String marque;

    static protected int nbVehicule;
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


    void afficherFacture(int nbJours)
    {
        afficherDetails();
        System.out.println("Cout total de location (" + nbJours + " jours) : " + calculerCoutLocation(nbJours) + " DT");
        //une methode concrete peut appeler des methode abstraite car le compilateur sait leurs signature dans la classe mere
    }



}
