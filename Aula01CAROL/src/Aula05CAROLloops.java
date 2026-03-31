import java.util.Scanner;

public class Aula05CAROLloops {
    public static void main(String[] args) {
        //while - do while - for

        // while
        // while (condição - expressão (<, >, <=, ==, !=) - true
        // codigo, ação, bloco logico a ser executado

        // while (true) {
        //      System.out.println("Ola mundo"); //loop infinito
        // }

    // do while
    // do{
    //rodar pelo menos uma unica vez
    //bloco logico

      //  System.out.println("ola mundo");

    /*    Scanner sc = new Scanner(System.in);

        int contador = 0;
        double media;
        double soma = 0;

        while (contador < 4) {
            System.out.printf("informe a %sª nota: ", contador+1);
            double notaUsuario = sc.nextDouble();

            soma = notaUsuario + soma;
            contador++; // = contador = contador + 1;
        }

        media = soma / contador;
        System.out.println("A média do aluno é de: " + media);


        //De acordo com a média do aluno, verifique:
        //  se a média maior que 7 => Aprovado
        if (media >= 7) {
            System.out.printf("O usuário foi aprovado com sucesso com a media de: %s", media);

            //  se a média for entre 4 e 6 => recuperação
        } else if (media >= 4 && media < 7) {
            System.out.printf("O usuário está de recuperação com a media de: %s", media);

            //  se a média for menor que 4 => reprovado
        } else {
            System.out.printf("o usuário está reprovado com a média de: %s", media);


        }



        int contador2 = 0;

        do {
            System.out.println("do/while");
            System.out.println(contador2);
            contador++;

        } while (contador2 < 4);



        //for -> quando sabemos a quantidade de vezes que o bloco ira repetir
        /*for -> (variavel inicialização; condição; incremento/decremento){
         bloco de codigo
           }  */


      /*  for (int i = 1; i <= 5; i ++){
            System.out.println("Valor de repetição "+ 1);
        }

        //estrutura de repetição que valida e exiba apenas numeros impares com for

        for (int i = 0; i <= 10; i++); {
            System.out.println();
        }*/


        //Receba do usuario um valor inteiro e, em seguida, mostre a tabuada desse valor

     Scanner sc = new Scanner(System.in);

        System.out.println("Informe um numero" );
        int num = sc.nextInt();

        for (int i = 1; i <= 10; i++) {

            int calculo = num * i;
            System.out.printf("\n%s x %s = %s", num , i, calculo);


        }
    }
}
