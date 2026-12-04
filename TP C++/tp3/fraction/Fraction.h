#ifndef FRACTION_H
#define FRACTION_H

class Fraction {
private:
    int num;
    int den;

public:
    Fraction(int n = 0, int d = 1);


    Fraction somme(const Fraction& other) const;
    void simplification();
    void afficher() const;
};

#endif