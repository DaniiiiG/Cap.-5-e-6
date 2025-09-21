#include <stdio.h>

//Array
int main() {
    int numeros[5] = {1, 2, 3, 4, 5};

    for (int i = 0; i < 5; i++) {
        printf("%d ", numeros[i]);
    }

    return 0;
}


//Struct
struct Livro {
    char titulo[50];
    char autor[50];
    int anoPublicacao;
};

int main() {
    struct Livro l1 = {"Dom Casmurro", "Machado de Assis", 1899};

    printf("Título: %s\nAutor: %s\nAno: %d\n",
           l1.titulo, l1.autor, l1.anoPublicacao);

    return 0;
}

//Array: coleção homogênea (mesmo tipo). Struct/Classe: coleção heterogênea (diferentes tipos de dados relacionados).
//Usar array quando há apenas valores do mesmo tipo. Usar struct/classe quando os dados têm múltiplos atributos e precisam de organização.



