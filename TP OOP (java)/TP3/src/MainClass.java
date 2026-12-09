
public class MainClass {
    public static void main (String[] args) {
        //Vehicule v = new Vehicule("123 TU 4567", "Renault");  //1-cette ligne fait un erreur car on ne peut pas instancier une classe abstraite

        //2-bien qu'on ne puisse pas appeler ce constructeur mais il est necessaire pour initialiser les attributs (on l'utilise via la fonction super dans les classes filles)

        Voiture voiture = new Voiture("123 TU 4567", "Renault" , 4);
        voiture.afficherDetails();
    }
}