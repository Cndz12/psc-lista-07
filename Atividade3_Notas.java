import java.util.*;

public class Atividade3_Notas {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Double> notas = new ArrayList<>();

        while (true) {
            System.out.print("Digite uma nota (-1 para sair): ");
            double n = in.nextDouble();
            if (n == -1) break;
            notas.add(n);
        }

        if (notas.isEmpty()) {
            System.out.println("Nenhuma nota foi informada.");
            return;
        }

        double soma = 0;
        for (double n : notas) soma += n;
        double media = soma / notas.size();

        System.out.println("\nQuantidade de notas: " + notas.size());
        System.out.println("Notas na ordem digitada: " + notas);
        System.out.println("\nNotas na ordem inversa:");
        for (int i = notas.size() - 1; i >= 0; i--) {
            System.out.println(notas.get(i));
        }

        int acimaMedia = 0;
        int abaixoSete = 0;
        for (double n : notas) {
            if (n > media) acimaMedia++;
            if (n < 7) abaixoSete++;
        }

        System.out.println("\nSoma das notas: " + soma);
        System.out.println("Média das notas: " + media);
        System.out.println("Notas acima da média: " + acimaMedia);
        System.out.println("Notas abaixo de 7: " + abaixoSete);
    }
}
