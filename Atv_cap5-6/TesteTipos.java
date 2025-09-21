public class TesteTipos {
    public static void main(String[] args) {
        int num = 10;
        //ERRO: tipos incompatíveis

        System.out.println(num + 5);
    }
}

//Java não permite a troca de tipo porque faz checagem em tempo de compilação. Python permite, mas o erro só aparece em tempo de execução.
//Vantagens estática (Java): mais segurança e performance. Vantagens dinâmica (Python): mais flexibilidade e produtividade, mas menos segurança.
