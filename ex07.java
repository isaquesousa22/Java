import java.util.Scanner;

public class ex07 {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double num1 = leia.nextDouble();

        System.out.print("Digite o segundo número: ");
        double num2 = leia.nextInt();

        System.out.print("Digite o terceiro número: ");
        double num3 = leia.nextInt();

        double maior = num1;
        double menor = num1;


        if (num2 > maior) {
            maior = num2;
        }
        if (num3 > maior) {
            maior = num3;
        }


        if (num2 < menor) {
            menor = num2;
        }
        if (num3 < menor) {
            menor = num3;
        }


        if (num1 == num2 && num2 == num3) {
            System.out.println("⚠️ Todos os números são iguais: " + num1);
        }
        else if (num1 == num2) {
            System.out.println("⚠️ Número repetido: " + num1);
        }
        else if (num1 == num3) {
            System.out.println("⚠️ Número repetido: " + num1);
        }
        else if (num2 == num3) {
            System.out.println("⚠️ Número repetido: " + num2);
        }
        else {
            System.out.println("✅ Não há números repetidos");
        }

        System.out.println("🔝 Maior número: " + maior);
        System.out.println("🔻 Menor número: " + menor);

        leia.close();
    }
}