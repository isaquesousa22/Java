import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        int opcao = 0;

        while (opcao != 2) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Iniciar");
            System.out.println("2 - Sair");
            System.out.print("Escolha: ");
            opcao = leia.nextInt();
            leia.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Quantas tentativas?: ");
                    int qntd = leia.nextInt();

                    int contador = 0;
                    int sucesso = 0;

                    while (contador < qntd) {
                        System.out.println("\nTentativa " + (contador + 1));

                        System.out.print("Usuario: ");
                        String user = leia.next();

                        System.out.print("Senha: ");
                        int senha = leia.nextInt();

                        if (user.equals("admin") && senha == 1234) {
                            System.out.println("✅ Acesso aprovado!");
                            sucesso = 1;
                            break;
                        } else {
                            System.out.println("❌ Acesso negado!");
                        }

                        contador++;
                    }


                    if (sucesso == 0) {
                        System.out.println("\nVocê errou todas as tentativas!");
                        System.out.println("1 - Tentar novamente");
                        System.out.println("2 - Voltar ao menu");
                        System.out.print("Escolha: ");
                        int escolha = leia.nextInt();

                        if (escolha == 1) {
                            opcao = 1;
                        } else {
                            opcao = 0;
                        }
                    }

                    break;

                case 2:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        leia.close();
    }
}