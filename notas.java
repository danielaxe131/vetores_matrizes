package atividades2;
import java.util.Scanner;

public class notas {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);
        double[] notas = new double[4];
        double soma = 0;

        for (int i = 0; i < 4; i++) {
            System.out.print("Digite a nota " + (i+1) + ": ");
            notas[i] = en.nextDouble();
            soma += notas[i];
        }

        System.out.println("Notas digitadas:");
        for (int i = 0; i < 4; i++) {
            System.out.println(notas[i]);
        }

        double media = soma / 4;
        System.out.printf("Média: %.2f\n", media);

        en.close();
    }
}
