import java.util.*;

public class Atividade2_Crime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String[] perguntas = {
            "Telefonou para a vítima?",
            "Esteve no local do crime?",
            "Mora perto da vítima?",
            "Devia para a vítima?",
            "Já trabalhou com a vítima?"
        };

        int respostasPositivas = 0;

        for (String p : perguntas) {
            System.out.print(p + " (s/n): ");
            String resposta = in.next().toLowerCase();
            if (resposta.equals("s")) {
                respostasPositivas++;
            }
        }

        System.out.println("\nClassificação:");
        if (respostasPositivas == 2) {
            System.out.println("Suspeita");
        } else if (respostasPositivas >= 3 && respostasPositivas <= 4) {
            System.out.println("Cúmplice");
        } else if (respostasPositivas == 5) {
            System.out.println("Assassino");
        } else {
            System.out.println("Inocente");
        }
    }
}
