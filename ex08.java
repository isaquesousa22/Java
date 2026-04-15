import java.util.*;

public class ex08 {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.print("Digite o ano: ");
        int ano = leia.nextInt();

        System.out.print("Digite o mês (1-12): ");
        int mes = leia.nextInt();


        if (mes < 1 || mes > 12) {
            System.out.println("❌ Mês inválido!");
        } else {

            int dias = 0;


            if (mes == 2) {
                if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
                    dias = 29;
                } else {
                    dias = 28;
                }
            }

            else if (mes == 1 || mes == 3 || mes == 5 || mes == 7 ||
                    mes == 8 || mes == 10 || mes == 12) {
                dias = 31;
            }

            else {
                dias = 30;
            }

            System.out.println("📅 Esse mês tem " + dias + " dias.");
        }

        leia.close();
    }
}