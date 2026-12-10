
public class MainClass {
    public static void main (String[] args) {
        //Vehicule v = new Vehicule("123 TU 4567", "Renault");  //1-cette ligne fait un erreur car on ne peut pas instancier une classe abstraite

        //2-bien qu'on ne puisse pas appeler ce constructeur mais il est necessaire pour initialiser les attributs (on l'utilise via la fonction super dans les classes filles)

        Vehicule[] flotte = new Vehicule[4];

        flotte[0] = new Voiture("123 TU 4567", "Renault", 5);
        flotte[1] = new Moto("98 TU 1122", "Yamaha", 600);
        flotte[2] = new Camion("45 TU 8899", "Mercedes", 3500.0);
        flotte[3] = new Voiture("210 TU 3344", "Peugeot", 4);

        double somme = 0;
        for (int i=0; i<4;i++)
        {
            flotte[i].afficherFacture(5);
            somme += flotte[i].calculerCoutLocation(5);
        }

        System.out.println(somme);
        System.out.println(Vehicule.nbVehicule);

        //10- le JVM ne s'interesse pas au type static de declaration mais il s'interesse au type dynamique qui est associe aux objets a l'execution
        //ce mecanisme est appele le polymorphisme

        //11 - il faut utiliser instanceof pour verifier si la vehicule s'agit d un camion pour que flotte[i].peutTransporter(500) compile car cette methode n'est pas une methode de la classe Vehicule mais
        // c'est une methode specifique au Camion


        for(int i=0;i<4;i++)
        {
            if(flotte[i] instanceof Camion)
            {
                Camion camion = (Camion) flotte[i]; //downcasting
                System.out.println("peut transporter 500? "+ camion.peutTransporter(500));
            }
        }

        //12- le role d'une methode abstraire est d etre redefini dans les sous classes concrete ce qui est incompatible par chacun des modificateur
        //final : on ne peut pas la changer
        //private : elle ne peut pas etre acceder par les classes fille
        //static : elle est partager elle meme pour tout les classes filles


        //13- on utilise une classe abstraite pour factoriser les methode et les attributs partage entre plusieurs classes proches
        //tout en imposant les implementer pour toute classe fille

        //exemple : la classe Vehicule regroupe des donnee et comportement commune a toute les vehicule comme immatriculation , marque , afficherFacture().. etc
        //mais la notion de vehicule est tres generale pour qu'elle soit une classe concrete donc on l'implemente comme classe abstraite
        // et on fait heriter d elle les autres classes chacun ayant ses propres formule pour calculer le cout  et son propre affichage

    }

}

