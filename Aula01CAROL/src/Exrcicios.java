import java.util.Scanner;

public class Exrcicios {
    public static void main(String[] args) {

        // Exercício 2 — Par ou Ímpar
        // Declare um número inteiro
        //Verifique se ele é:
        //Par
        //Ímpar

        Scanner sc = new Scanner(System.in);

        System.out.println("Informe par ou impar");
        int numero = sc.nextInt();

        if (numero % 2 == 0) {
            System.out.println("numero par ");
        } else {
            System.out.println("numero impar");
        }

        //Exercício 3 — Maior de Idade
        // Declare uma variável idade
        //Verifique:
        //Se é maior ou igual a 18 → "Maior de idade"
        //Caso contrário → "Menor de idade"


        System.out.println("Idade");
        int idade = sc.nextInt();

        if (idade >= 18) {
            System.out.println("Maior de idade");
        } else {
            System.out.println("Menor de idade");
        }

        //Exercício 4 — Classificação de Nota
        //Crie um programa que classifique uma nota:
        //
        //Nota ≥ 7 → "Aprovado"
        //Nota ≥ 5 e < 7 → "Recuperação"
        //Nota < 5 → "Reprovado"

        System.out.println("Informe a nota do usuario");
        double notaUsuario = sc.nextDouble();

        if (notaUsuario >= 7) {

            System.out.println("Aprovado");
        } else if (notaUsuario >= 5 && notaUsuario < 7)
            System.out.println("Reprovado");


        //Exercício 5 — Maior entre dois números
        //Declare dois números
        //Mostre qual é o maior
        //Se forem iguais, informe


        System.out.println("Informe o primeiro numero:");
        int num1 = sc.nextInt();

        System.out.println("Informe o segundo nemero:");
        int num2 = sc.nextInt();

        if (num1 > num2) {
            System.out.println("O primeiro numero e maior");
        } else if (num2 < num1) {
            System.out.println("O segundo numero e maior");
        } else {
            System.out.println("Os numeros são iguais");
        }

        //Exercício 6 — Menu com Switch
        //Crie um programa com uma variável opcao:
        //
        //1 → "Cadastrar"
        //2 → "Editar"
        //3 → "Excluir"
        //4 → "Sair"
        //Outro valor → "Opção inválida"

        System.out.println("Escolha uma opção:\n1 - Cadastrar\n2 - Editar\n3 - Excluir\n4 - Sair");
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("1-Cadastrar");
                break;
            case 2:
                System.out.println("2-Editar");
                break;
            case 3:
                System.out.println("3- Excluir");
                break;
            case 4:
                System.out.println("4 - Sair");
                break;
            default:
                System.out.println("Opção invalida");


        }
        //Exercício 7 — Dia da Semana
        //Dado um número de 1 a 7, exiba o dia correspondente:

        System.out.println("Diagite um nemero de 1 a 7 para o dia da semana :");
        int diaSemana = sc.nextInt();
        switch (diaSemana) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Segunda");
                break;
            case 3:
                System.out.println("Terça");
                break;
            case 4:
                System.out.println("Quarta");
                break;
            case 5:
                System.out.println("Quinta");
                break;
            case 6:
                System.out.println("Sexta");
                break;
            case 7:
                System.out.println("Sabado");
                break;
            default:

                System.out.println("Opção invalida");


        }

        //Exercício 8 — Calculadora Simples
        //Crie um programa que:
        //
        //Declare dois números
        //Declare uma operação (+, -, *, /)
        //Use switch para realizar a operação

        System.out.print("Informe o primeiro numero: ");
        int _numero1 = sc.nextInt();

        System.out.print("Informe o segundo numero: ");
        int _numero2 = sc.nextInt();

        System.out.print("Digite a operação (+, -, *, /): ");
        String operacao = sc.next();

        switch (operacao) {
            case "+":
                System.out.println("Resultado: " + (_numero1 + _numero2));
                break;
            case "-":
                System.out.println("Resultado: " + (_numero1 - _numero2));
                break;
            case "*":
                System.out.println("Resultado: " + (_numero1 * _numero2));
                break;
            case "/":
                System.out.println("Resultado: " + (_numero1 / _numero2));
                break;
            default:
                System.out.println("Operação inválida");
                break;
        }


//Exercício 9 — Classificação de Temperatura
//Dado um valor de temperatura:
//
//≥ 35 → "Muito quente"
//≥ 25 e < 35 → "Agradável"
//≥ 15 e < 25 → "Frio"
//< 15 → "Muito frio"


        System.out.print("Informe a temperatura atual: ");
        double temp = sc.nextDouble();

        if (temp >= 35) {
            System.out.println("Muito quente");
        } else if (temp >= 25 && temp < 35) {
            System.out.println("Agradável");
        } else if (temp >= 15 && temp < 25) {
            System.out.println("Frio");
        } else {
            System.out.println("Muito frio");
        }


        //Exercício 10 — Login Simples
        //Crie um programa que:
        //
        //Declare:
        //usuário
        //senha
        //Verifique:
        //Se usuário = "admin" E senha = "1234" → "Login correto"
        //Caso contrário → "Acesso negado"


        System.out.print("Informe o login: ");
        String usuario = sc.next();

        System.out.print("Informe a senha: ");
        String senha = sc.next();

        if (usuario.equals("admin") && senha.equals("1234")) {
            System.out.println("Login correto");
        } else {
            System.out.println("Acesso negado");
        }


        // Desafio 1 — Múltiplas Condições (Pode Dirigir)

        System.out.print("Informe a idade: ");
        int idade1 = sc.nextInt();

        System.out.print("Informe se possui carteira de habilitação (true/false): ");
        boolean habilitacao = sc.nextBoolean();

        if (idade1 >= 18 && habilitacao) {
            System.out.println("Pode dirigir");
        } else {
            System.out.println("Não pode dirigir");
        }


    }
}