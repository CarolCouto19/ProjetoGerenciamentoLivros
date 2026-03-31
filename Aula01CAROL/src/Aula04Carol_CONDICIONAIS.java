import java.util.Scanner;

public class Aula04Carol_CONDICIONAIS {
    public static void main(String[] args) {

        //Condicionais - simples; compostas; encadeadas; usados no java

        int idade = 28;
        boolean documentos = true;

        // true / false

        if (idade >= 18 && documentos == true) {
            System.out.println("Liberado para entrar na balada"); // if simples

        } else {
            System.out.println("não liberado entrar na balada!"); //composta


        }


        // peça um
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe um numero para validar se e positivo, negativo ou zero");
        int numUsuario = sc.nextInt();

        //processamento de dados -> estrutura condicional aninhada (encadeada)

        if (numUsuario > 0) {
            System.out.println("numero positivo ");

        } else if (numUsuario < 0) {
            System.out.println("numero negativo");

        } else {
            System.out.println("numero e zero");
        }


        //duas entradas
        double altura = sc.nextDouble();
        double peso = sc.nextDouble();

        //processamento de dados:

        double imc = peso / (altura * altura);

        //saida de dados

        if (imc <= 18.5)        {
            System.out.println(" o usuario esta abaixo do peso " + imc);
        } else if (imc > 18.5 && imc <= 29.9) {
            System.out.println("o usuario esta saudavel" + imc);
        } else if (imc >= 30 && imc <= 34.9) {
            System.out.println("o usuario esta em obsidade I " + imc);
        } else if (imc >= 35 && imc <= 39.9) {
            System.out.println("o ususario esta em obesidade grau II");
        } else if (imc >= 40) {
            System.out.println("obesidades grau III" + imc);
        } else {
            System.out.println("ocorreu um erro /tente novamente mais tarde!");
        }




    }
}