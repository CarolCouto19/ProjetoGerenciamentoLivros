import java.util.Scanner;

public class Aula02CAROL{
    public static void main(String[] args) {
        // entrada de dados - processamento de dados - saida de dados

        //tipo -

        // = ==

        // instanciando a funçao Scanner para entrada de dados

        Scanner scanner = new Scanner(System.in);

        System.out.println("Olà, informe o seu nome: ");
        String nomeUsuario = scanner.nextLine();

        System.out.println("Informe sua idade: ");
        int idadeUsuario = scanner.nextInt();

        System.out.println("Informe sua altura");
        double alturaUsuario = scanner.nextDouble();




        System.out.println("\nSeja bem vindo ao siatema! \nUsuario: " + nomeUsuario + "\nidade " + idadeUsuario + "\naltura " + alturaUsuario);

        scanner.close();
    }
}
