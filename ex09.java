import java.util.Scanner;

public class ex09 {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 2) {
            System.out.println("\n=== SISTEMA DE NOTAS ===");
            System.out.println("1 - Calcular média");
            System.out.println("2 - Sair");
            System.out.print("Escolha: ");
            opcao = leia.nextInt();
            leia.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite a nota 1: ");
                    double n1 = leia.nextDouble();

                    System.out.print("Digite a nota 2: ");
                    double n2 = leia.nextDouble();
                    System.out.println("_______________________________");

                    double media = (n1 + n2) / 2;

                    System.out.printf("Média: %.2f " , media);


                    if (media >= 7) {
                        System.out.println("✅ Aprovado direto!: ");
                    }
                    else if (media >= 4) {
                        System.out.println("🟡 Em recuperação! ");

                        System.out.print("Digite a nota da recuperação: ");
                        double rec = leia.nextDouble();

                        double novaMedia = (media + rec) / 2;

                        System.out.printf("Nova média: %.2f" , novaMedia);

                        if (novaMedia >= 5) {
                            System.out.println("✅ Aprovado na recuperação!");
                        } else {
                            System.out.println("❌ Reprovado após recuperação!");
                        }
                    }
                    else {
                        System.out.println("❌ Reprovado direto!");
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