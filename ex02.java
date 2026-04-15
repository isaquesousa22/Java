import java.util.*;

public class ex02 {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        System.out.println("Digite o horário em (HH:mm): ");
        String horario = leia.next();

        try {
            String[] partes = horario.split(":");

            int hora = Integer.parseInt(partes[0]);
            int minuto = Integer.parseInt(partes[1]);

            if (hora < 0 || hora > 23 || minuto < 0 || minuto > 59) {
                System.out.println("❌ Horário inválido!");
            } else {

                if (hora < 6) {
                    System.out.println("🌙 Madrugada");
                } else if (hora < 12) {
                    System.out.println("☀️ Manhã");
                } else if (hora < 18) {
                    System.out.println("🌤️ Tarde");
                } else {
                    System.out.println("🌆 Noite");
                }
            }
        }catch (Exception e) {

            System.out.println("❌ Formato inválido! Use HH:mm,  exemplo:\n 12:30");
            System.out.println("______________________");
            System.out.println("Caso você coloque letras tu é burro");
        }

        leia.close();
    }
}