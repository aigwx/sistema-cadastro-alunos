import java.util.Scanner;

public class Exer01 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Qual é o seu nome: ");
        String nome = scan.nextLine();

        System.out.println("Qual é o seu curso?");
        String curso = scan.nextLine();

        System.out.println("Qual a sua idade?");
        int idade = scan.nextInt();


        System.out.println("Meu nome é " + nome +  ",meu curso é " + curso +  ",e tenho " + idade + ",anos. ");


    }
}
