#include "Fraction.h"

#include <cstdlib>
#include <iostream>
#include <numeric>

Fraction::Fraction(int n, int d) : num(n), den(d) {
    if (den == 0) {
        std::cout << "erreur : le denominateur ne peut pas etre nul" << std::endl;
        std::exit(1);
    }
    if (den < 0) {
        num = -num;
        den = -den;
    }
}

Fraction Fraction::somme(const Fraction& other) const {
    return Fraction(num * other.den + other.num * den, den * other.den);
}

void Fraction::simplification() {
    if (num == 0) {
        den = 1;
        return;
    }
    int g = std::gcd(num, den);
    num /= g;
    den /= g;
}

void Fraction::afficher() const {
    std::cout << num << "/" << den << std::endl;
}