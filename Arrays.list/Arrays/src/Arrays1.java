import java.util.Scanner;

public class Arrays1 {
    public static void main(String[] args) {
        // array -> posições fixas (definir)
        // array -> tipos únicos (homogênios)
        // arrays -> sempre começarão com o índice 0
        // arrays?? -> tipo[] nomeGenerico = new tipo[tamanho];

        // é um meio de instância (criação) do array
//        String[] cestaFrutas = new String[6];
//
//        cestaFrutas[0] = "Abacate";
//        cestaFrutas[1] = "Abacaxi";
//        cestaFrutas[2] = "Lichia";
//        cestaFrutas[3] = "Tomate";
//        cestaFrutas[4] = "Morango";
//        cestaFrutas[5] = "Pinha";
//
//        Arrays.sort(cestaFrutas);
//
////        System.out.println();
//
////        System.out.println(cestaFrutas[0]);
//
//        int tamanhoArray = cestaFrutas.length;
//
//        //maneira para visualização dos dados do array
////        for (int i = 0; i < cestaFrutas.length; i++) {
////            System.out.println(cestaFrutas[i]);
////        }
//
//        // outra possibilidade -> for-each
//        for (String frutas : cestaFrutas){
//            System.out.println(frutas);
//        }
//
//        // é um meio de criação de array
//        String[] cestaFrutas2 = {"banana", "mamão", "uva", "maça"};

//        System.out.println(cestaFrutas2[0]);


        //importação do scanner --> C.R.U.D.
        Scanner sc = new Scanner(System.in);

        System.out.println("informe um valor para armazenar os nomes: ");
        int valorInformado = sc.nextInt();

        String[] nomes = new String[valorInformado];

        for (int i = 0; i < nomes.length; i++) {
            System.out.printf("\ninforme o %s nome: ", i+1);

            String nomeInformado = sc.next();

            nomes[i] = nomeInformado;
        }

        for (String nome : nomes) {
            System.out.println(nome);
        }

        //criar duas listas (arrays)
        // 1. lista de nomes (5 posições)
        String[] nomes = {"Guilherme", "Olivia", "Natan", "Augustinho", "Bebel"};

        // 2. lista de idade (5 posições)
        int[] idade = {23, 54, 12, 34, 28};

        // exibir o nome e a idade da pessoa (juntos)
        for (int i = 0; i < 5; i++) {
            System.out.printf("\n%sº nome: %s | idade: %d anos", i+1, nomes[i], idade[i]);


    }

}
