#include <stdio.h>

void contador() {
    int a = 0;        //Automática
    static int b = 0; //Estática

    a++;
    b++;

    printf("a = %d, b = %d\n", a, b);
}

int main() {
    contador();
    contador();
    contador();
    return 0;
}

//a sempre reinicia do zero porque é automática
//b mantém o valor entre chamadas porque é estática