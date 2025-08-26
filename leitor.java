package atividades2;
import java.util.Scanner;

public class leitor {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o número " + (i+1) + ": ");
            numeros[i] = en.nextInt();
        }

        System.out.println("Números digitados:");
        for (int i = 0; i < 5; i++) {
            System.out.println(numeros[i]);
        }

        en.close();
    }
}
