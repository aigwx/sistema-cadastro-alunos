import java.util.Scanner;

public class Exer02 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Qual é o seu nome: ");
        String nome = scan.nextLine();

        System.out.println("Qual é o seu curso?");
        String curso = scan.nextLine();

        System.out.println("Qual a sua idade?");
        int idade = scan.nextInt();

        System.out.println("Informações do solicitante: Nome " + nome + " Curso " + curso );

        if (idade >= 18){
            System.out.println("Você já pode tirar a carteira de motorista.");
        } else {
            System.out.println("Você ainda não tem idade suficiente.");
        }

    }
}
