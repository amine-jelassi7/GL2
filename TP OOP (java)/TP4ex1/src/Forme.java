public interface Forme {
    //1- Le compilateur ajoute implicitement : public static final
    double PI = 3.14159;

    //1- Le compilateur ajoute implicitement : public abstract
    double surface();
    double perimetre();

    default void afficherInfos()
    {
        System.out.println("perimetre : "+perimetre());
        System.out.println("surface : "+surface());
    }

}
