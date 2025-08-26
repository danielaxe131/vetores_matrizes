package atividades2;
import java.util.Scanner;

public class contrario {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);
        double[] numeros = new double[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o número " + (i+1) + ": ");
            numeros[i] = en.nextDouble();
        }

        System.out.println("Números na ordem inversa:");
        for (int i = 9; i >= 0; i--) {
            System.out.println(numeros[i]);
        }

        en.close();
    }
}
