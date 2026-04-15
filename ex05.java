import java.util.*;

public class ex05 {
    public static void main(String[] args){
        Scanner leia = new Scanner(System.in);
        int contador = 0;

        System.out.println("=== Descubra se é palíndromo ===\n OBS: Um número é palíndromo quando ele é igual ao contrário.");
        System.out.println("____________________________________");

        System.out.println("Quantas vezes você vai realizar esse processo?: ");
        int qntd = leia.nextInt();


        while (contador < qntd){
            System.out.println("\n--- Tentativa " + (contador + 1) + " ---");

            System.out.print("Digite um número de 4 dígitos: ");
            int num = leia.nextInt();


            if (num < 1000 || num > 9999) {
                System.out.println("❌ Número inválido! Digite 4 dígitos.");
                continue;

            } else {
                int a = num / 1000;
                int b = (num / 100) % 10;
                int c = (num / 10) % 10;
                int d = num % 10;

                int invertido = d * 1000 + c * 100 + b * 10 + a;

                if (num == invertido) {
                    System.out.println("✅ O seu número, "+ num +",É palíndromo!");
                } else {
                    System.out.println("❌ Não é palíndromo");
                }
            }

            contador++;
        }


        leia.close();
    }
}