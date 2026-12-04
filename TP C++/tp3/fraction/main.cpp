#include "Fraction.h"

int main() {
    Fraction f1(1, 3);
    Fraction f2(2, 4);
    Fraction f = f1.somme(f2);
    f.simplification();
    f.afficher(); // Affiche 5/6

    return 0;
}