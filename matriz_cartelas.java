package atividades2;

import java.util.Scanner;
import java.io.*;
import java.util.Random;
import java.util.Arrays;

public class matriz_cartelas {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);
        Random rand = new Random();

        final int NUMEROS = 6;
        final int MAX = 60;

        System.out.print("Quantas cartelas deseja preencher? ");
        int N = en.nextInt();

        int[][] cartelas = new int[N][NUMEROS];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < NUMEROS; j++) {
                int num;
                boolean repetido;
                do {
                    num = rand.nextInt(MAX) + 1;
                    repetido = false;
                    for (int k = 0; k < j; k++) {
                        if (cartelas[i][k] == num) {
                            repetido = true;
                            break;
                        }
                    }
                } while (repetido);
                cartelas[i][j] = num;
            }
            Arrays.sort(cartelas[i]);
        }

        int[] sorteio = new int[NUMEROS];
        for (int i = 0; i < NUMEROS; i++) {
            int num;
            boolean repetido;
            do {
                num = rand.nextInt(MAX) + 1;
                repetido = false;
                for (int j = 0; j < i; j++) {
                    if (sorteio[j] == num) {
                        repetido = true;
                        break;
                    }
                }
            } while (repetido);
            sorteio[i] = num;
        }
        Arrays.sort(sorteio);

        try {
            PrintWriter pw = new PrintWriter(new FileWriter("loteria.txt"));
            pw.println(N);
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < NUMEROS; j++) {
                    pw.print(cartelas[i][j] + " ");
                }
                pw.println();
            }
            for (int i = 0; i < NUMEROS; i++) {
                pw.print(sorteio[i] + " ");
            }
            pw.close();
        } catch (IOException e) {
            System.out.println("Erro ao gravar arquivo.");
        }
        try {
            Scanner arq = new Scanner(new File("loteria.txt"));
            int totalCartelas = arq.nextInt();
            int[][] cartelasArq = new int[totalCartelas][NUMEROS];
            for (int i = 0; i < totalCartelas; i++) {
                for (int j = 0; j < NUMEROS; j++) {
                    cartelasArq[i][j] = arq.nextInt();
                }
            }
            int[] sorteioArq = new int[NUMEROS];
            for (int i = 0; i < NUMEROS; i++) {
                sorteioArq[i] = arq.nextInt();
            }
            arq.close();

            System.out.print("Números sorteados: ");
            for (int num : sorteioArq) System.out.print(num + " ");
            System.out.println();

            for (int i = 0; i < totalCartelas; i++) {
                int acertos = 0;
                for (int j = 0; j < NUMEROS; j++) {
                    for (int k = 0; k < NUMEROS; k++) {
                        if (cartelasArq[i][j] == sorteioArq[k]) acertos++;
                    }
                }
                System.out.print("Cartela " + (i + 1) + ": ");
                for (int j = 0; j < NUMEROS; j++) System.out.print(cartelasArq[i][j] + " ");
                System.out.println("-> Acertos: " + acertos);
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo.");
        }

        en.close();
    }
}
