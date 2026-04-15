import java.util.Scanner;

public class ex03 {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        int opcao = 0;

        System.out.println("=== Banco Sousa ===");
        System.out.println("Coloque o seu salário e veja se tem direito a empréstimo");

        while (opcao != 2) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Empréstimos");
            System.out.println("2 - Sair");
            System.out.print("Escolha: ");
            opcao = leia.nextInt();
            leia.nextLine();

            switch (opcao) {
                case 1:

                    System.out.print("Informe seu salário: ");
                    double salario = leia.nextDouble();

                    System.out.print("Seu nome está limpo (Sim/Não)?: ");
                    String nome = leia.next();

                    if (salario >= 3000 && nome.equalsIgnoreCase("Sim")) {
                        System.out.println("✅ Aprovado");
                    }
                    else if (salario >= 1500 && salario < 3000 && nome.equalsIgnoreCase("Sim")) {
                        System.out.println("🟡 Está em análise manual, aguarde");
                    }
                    else {
                        System.out.println("❌ Negado");
                    }

                    break;

                case 2:
                    System.out.println("Encerrando....");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        leia.close();
    }
}