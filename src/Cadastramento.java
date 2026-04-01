import java.util.ArrayList;
import java.util.Scanner;

public class Cadastramento {
    public static void main(String[] args) throws InterruptedException {

        Scanner scan = new Scanner(System.in);
        int opcao;

        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Double> notas = new ArrayList<>();

        do { // este é o menu que aparece no terminal
            System.out.println("\n--- Sistema de Alunos ---");
            System.out.println("1. Cadastrar aluno");
            System.out.println("2. Listar alunos");
            System.out.println("3. Buscar aluno");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scan.nextInt();

            switch (opcao) { // essas são as opções que aparecem após selecionadas acima.
                case 1:
                    scan.nextLine();// server para consumir o enter e não pular sozinho.
                    System.out.println("Nome do aluno: ");
                    String nome = scan.nextLine();
                    System.out.println("Nota do aluno: ");
                    double nota = scan.nextDouble();
                    if (nota >= 0 && nota <= 10) {
                        nomes.add(nome);// adiciona o nome do aluno a lista de nomes
                        notas.add(nota); //adiciona a nota do aluno a lista de notas
                        Thread.sleep(1000); // pausa 1 segundos
                        System.out.println("Aluno cadastrado com sucesso.");
                    } else {
                        System.out.println("Nota inválida, deve ser entre 0 e 10.");
                    } break;
                case 2:
                    if (nomes.isEmpty()) {
                        System.out.println("Nenhum aluno cadastrado.");
                    } else {
                        System.out.println("Carregando Alunos Cadastrados.");
                        Thread.sleep(2000); // pausa 2 segundos
                        for ( int i = 0; i <nomes.size(); i++){ // retorna o tamanho da lista ou seja a quantidade de alunos cadastrados
                            String situacao = notas.get(i) >= 6 ? "Aprovado" : " Reprovado"; //(operador ternario) if-else comprimido se nota for maior que 6 aprovado, se não reprovado
                            System.out.println("Aluno: " + nomes.get(i) + " | Nota: " + notas.get(i) + "|" + situacao);
                        }
                    } break;
                case 3:
                    scan.nextLine();
                    System.out.println("Digite o nome do aluno:");
                    String nomeBuscado = scan.nextLine();
                    boolean encontrado = false;

                    for ( int i = 0; i <nomes.size(); i++){
                        if (nomes.get(i).equals(nomeBuscado)) {
                            System.out.println("Carregando...");
                            Thread.sleep(1000); // pausa 2 segundos
                            System.out.println("Aluno: " + nomes.get(i) + " | Nota: " + notas.get(i));
                            encontrado = true;
                        }

                    }
                    if (encontrado == false){
                        System.out.println("Aluno não encontrado.");
                    } break;




                case 4:
                    System.out.println("Encerrando o sistema...");
                    Thread.sleep(2000); // pausa 2 segundos
                    break;
                default: System.out.println("Digite uma opção válida.");
            }

        } while (opcao != 4);

        System.out.println("Sistema encerrado.");



    }
}
