#include <fstream>
#include <iostream>
#include <limits>
#include <string>

void test() {
    std::ofstream f1("example.txt", std::ios::out);
    f1 << "Hello World!\n";
    f1.close();

    std::ofstream f2("example.txt", std::ios::app);
    f2 << "Appending text.\n";
    f2.close();

    std::ifstream f3("example.txt", std::ios::in);
    std::string line;
    while (std::getline(f3, line)) {
        std::cout << line << '\n';
    }
    f3.close();
}

class Ficher {
    std::string nom;

public:
    Ficher(const std::string& nom) : nom(nom) {}

    void remplir_fichier() {
        std::string np;
        int a;
        float p;
        std::ofstream f(nom, std::ios::app);

        if (!f) {
            std::cout << "Impossible d'ouvrir le fichier\n";
            return;
        }

        std::cout << "saisir le nom et le prenom de personne: ";
        std::getline(std::cin >> std::ws, np);
        std::cout << "saisir son age: ";
        std::cin >> a;
        std::cout << "saisir son poids: ";
        std::cin >> p;

        f << np << '\n'
          << a << '\n'
          << p << '\n';
    }

    void afficher_ficher() {
        std::ifstream f(nom);
        std::string np;
        int a;
        float p;

        if (!f) {
            std::cout << "ce fichier n'existe pas\n";
            return;
        }

        while (std::getline(f, np) && (f >> a >> p)) {
            std::cout << "nom: " << np << " age: " << a << " poids: " << p << '\n';
            f.ignore(std::numeric_limits<std::streamsize>::max(), '\n');
        }
    }
};

int main() {
    Ficher f("example.txt");
    f.remplir_fichier();
    f.afficher_ficher();
    return 0;
}