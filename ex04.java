import java.util.*;

public class ex04 {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.print("Digite o lado A: ");
        double a = leia.nextDouble();

        System.out.print("Digite o lado B: ");
        double b = leia.nextDouble();

        System.out.print("Digite o lado C: ");
        double c = leia.nextDouble();

        if (a + b > c && a + c > b && b + c > a) {

            if (a == b && b == c) {
                System.out.println("🔺 Triângulo Equilátero");
            }
            else if (a == b || a == c || b == c) {
                System.out.println("🔺 Triângulo Isósceles");
            }
            else {
                System.out.println("🔺 Triângulo Escaleno");
            }

        } else {
            System.out.println("❌ Os valores NÃO formam um triângulo!");
        }

        leia.close();
    }
}