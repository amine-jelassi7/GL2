
public class MainClass{
    public static void main(String[] args){
        //Rectangle rectangle = new Rectangle(2,5);

        //rectangle.afficherInfos(); //3 - on peut appeler cette methode sans la redefinir dans rectangle

        Forme [] tab = new Forme[2];
        tab[0] = new Cercle(2);
        tab[1] = new Rectangle(4, 3);

        for(int i=0;i<2;i++)
        {
            tab[i].afficherInfos();
        }

        // Forme f = new Forme();
        // 4 - resultat : erreur de compilation ("forme is abstract; cannot be instantiated").
        // Une interface ne possède pas de constructeur et ne   peut pas être instanciée directement.


        //5- surface() et perimetre() sont des methode abstraite
        // on ne peut pas ecrire new Forme() tout simplement car les interfaces n'ont pas un constructeur donc on ne peut pas l appeler
        // on utilise un tableau de type Forme pour utiliser le polymorphisme pour stoquer plusieurs objects dans un meme tableau
        // on utilise des interfaces au lieu des classes abstraite notament car elle nous offre l heritage multiple chez les interfaces
    }
}