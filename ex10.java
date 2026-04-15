import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 2) {
            System.out.println("\n=== SEMÁFORO INTELIGENTE ===");
            System.out.println("1 - Verificar situação");
            System.out.println("2 - Sair");
            System.out.print("Escolha: ");
            opcao = leia.nextInt();
            leia.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Tem carros? (sim/não): ");
                    String c = leia.nextLine();

                    System.out.print("Tem pedestres? (sim/não): ");
                    String p = leia.nextLine();

                    boolean carros = c.equalsIgnoreCase("sim");
                    boolean pedestres = p.equalsIgnoreCase("sim");

                    if (carros && pedestres) {
                        System.out.println("🚗 Prioridade para carros");
                    }
                    else if (!carros && pedestres) {
                        System.out.println("🚶 Liberar pedestres");
                    }
                    else if (!carros && !pedestres) {
                        System.out.println("⏸️ Manter estado atual");
                    }
                    else {
                        System.out.println("🚗 Carros liberados");
                    }

                    break;

                case 2:
                    System.out.println("Encerrando semáforo...");
                    break;

                default:
                    System.out.println("❌ Opção inválida!");
            }
        }

        leia.close();
    }
}