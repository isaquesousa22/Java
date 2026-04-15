import java.util.*;
public class ex06 {
    public static void main(String[] args){
        Scanner leia = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 2) {
            System.out.println("\n=== ESTACIONAMENTO ===");
            System.out.println("1 - Calcular valor");
            System.out.println("2 - Sair");
            System.out.print("Escolha: ");
            opcao = leia.nextInt();
            leia.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite a quantidade de horas: ");
                    int horas = leia.nextInt();

                    if (horas <= 0) {
                        System.out.println("❌ Entrada inválida!");
                    } else if (horas == 1) {
                        System.out.println("💰 Valor: R$ 5");
                    } else if (horas <= 3) {
                        System.out.println("💰 Valor: R$ 10");
                    } else if (horas <= 6) {
                        System.out.println("💰 Valor: R$ 15");
                    } else {
                        System.out.println("💰 Valor: R$ 20");
                    }
                    break;

                case 2:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("❌ Opção inválida!");
            }
        }

        leia.close();
    }
}
