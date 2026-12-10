public class MainClass {
    public static void main(String[] args) {
    //on peut aussi utiliser
    //public static void main(String[] args) throws EtagerePleineException
        // 1. division entiere par zero
        // exception observe : ArithmeticException
        try {
            int resultat = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("erreur arithmetique : impossible de diviser par zero");
        } catch (Exception e) {
            System.out.println("erreur generale : " + e.getMessage());
        } finally {
            System.out.println("fin du traitement");
        }

        // 2. acces à la case d indice 3 d un tableau de 3 entiers
        // exception observe : ArrayIndexOutOfBoundsException
        try {
            int[] tab = {10, 20, 30};
            System.out.println(tab[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("erreur de tableau : indice hors limites");
        } catch (Exception e) {
            System.out.println("erreur generale : " + e.getMessage());
        } finally {
            System.out.println("fin du traitement");
        }

        // 3. conversion de la chaine "12a" en entier
        // exception observe : NumberFormatException
        try {
            int nombre = Integer.parseInt("12a");
        } catch (NumberFormatException e) {
            System.out.println("erreur de conversion : la chaine n est pas un entier valide.");
        } catch (Exception e) {
            System.out.println("erreur generale : " + e.getMessage());
        } finally {
            System.out.println("fin du traitement");
        }

        // 4. appel d une methode sur une reference null
        // exception observe : NullPointerException
        try {
            String texte = null;
            System.out.println(texte.length());
        } catch (NullPointerException e) {
            System.out.println("erreur de reference : l objet est null.");
        } catch (Exception e) {
            System.out.println("erreur generale : " + e.getMessage());
            // La clause catch (Exception e) doit obligatoirement etre place en dernier (apres les catch specifiques)
            // sinon le compilateur genere une erreur car Exception capture toutes les erreurs et rend les blocs suivants inaccessibles
        } finally {
            System.out.println("fin du traitement");
        }


        Etagere etagere = new Etagere();

        try {
            etagere.ajouteLivre(new Livre("Clean Code"));
            etagere.ajouteLivre(new Livre("Design Patterns"));
            etagere.ajouteLivre(new Livre("Effective Java")); // declenche l exception
        } catch (EtagerePleineException e) {
            System.out.println("exception attrapee : " + e.getMessage());
        }
        // si on supprime le try/catch (sans mettre throws dans main) erreur de compilation :
        // "unreported exception EtagerePleineException; must be caught or declared to be thrown"
        // car EtagerePleineException herite de Exception (exception verifiee)



        //1- L execution du bloc try s arrete immediatement a la ligne qui provoque l erreur  les instructions suivantes dans ce bloc sont ignorees et le programme saute directement vers le bloc catch correspondant
        // 2-"throw" s utilise à l intérieur d une methode pour declencher manuellement une exception (ex: throw new EtagerePleineException("...");), tandis que "throws" s'utilise dans la signature de la methode pour déclarer qu elle peut propager une exception a la methode appelante
        // 3- parce que toutes les exceptions heritent de la classe mère Exception. Si catch(Exception e) est place en premier, il intercepte toutes les erreurs et rend les blocs catch specifiques suivants inaccessibles (ce qui provoque une erreur de compilation)
        // 4-oui, le bloc finally s execute systematiquement a la sortie du bloc try, qu une exception ait ete levee ou non (sauf arret brutal du programme via System.exit())
    }
}