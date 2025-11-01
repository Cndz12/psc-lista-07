import java.util.*;

public class Atividade4_Salario {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] faixas = new int[9]; 

        while (true) {
            System.out.print("Digite o valor das vendas do vendedor (ou -1 para sair): ");
            double vendas = in.nextDouble();
            if (vendas == -1) break;

            double salario = 200 + (vendas * 0.09);

            if (salario >= 200 && salario < 300) faixas[0]++;
            else if (salario < 400) faixas[1]++;
            else if (salario < 500) faixas[2]++;
            else if (salario < 600) faixas[3]++;
            else if (salario < 700) faixas[4]++;
            else if (salario < 800) faixas[5]++;
            else if (salario < 900) faixas[6]++;
            else if (salario < 1000) faixas[7]++;
            else faixas[8]++;
        }

        System.out.println("\nQuantidade de vendedores em cada faixa salarial:");
        System.out.println("$200 - $299: " + faixas[0]);
        System.out.println("$300 - $399: " + faixas[1]);
        System.out.println("$400 - $499: " + faixas[2]);
        System.out.println("$500 - $599: " + faixas[3]);
        System.out.println("$600 - $699: " + faixas[4]);
        System.out.println("$700 - $799: " + faixas[5]);
        System.out.println("$800 - $899: " + faixas[6]);
        System.out.println("$900 - $999: " + faixas[7]);
        System.out.println("$1000 ou mais: " + faixas[8]);
    }
}
