import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Administrador repo = new Administrador();

        System.out.println("\n --Registro de alunos Senai--");

        int opcao;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar pessoa");
            System.out.println("2 - Listar pessoas");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Primeiro Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Sobrenome: ");
                    String sobrenome = sc.nextLine();

                    // Gênero com 3 opções fixas
                    String genero = "";
                    int escolhaGenero;
                    do {
                        System.out.println("Escolha o gênero:");
                        System.out.println("1 - Masculino");
                        System.out.println("2 - Feminino");
                        System.out.println("3 - Outro");
                        System.out.print("Opção: ");
                        escolhaGenero = sc.nextInt();
                        sc.nextLine();

                        switch (escolhaGenero) {
                            case 1 -> genero = "Masculino";
                            case 2 -> genero = "Feminino";
                            case 3 -> genero = "Outro";
                            default -> System.out.println("Opção inválida! Tente novamente.");
                        }
                    } while (escolhaGenero < 1 || escolhaGenero > 3);

                    System.out.print("Data de Nascimento (dd/MM/yyyy): ");
                    String dataStr = sc.nextLine();
                    LocalDate dataNasc = LocalDate.parse(dataStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                    repo.cadastrar(nome, sobrenome, genero, dataNasc);
                }
                case 2 -> repo.listar();
                case 3 -> System.out.println("Agradecemos a interação, até a próxima!");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 3);

        sc.close();
    }
}