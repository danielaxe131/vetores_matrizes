package atividades2;

import java.util.Scanner;

import java.io.*;

public class matriz_media {
	 public static void main (String[]args) {
		 
		 Scanner en = new Scanner(System.in);

	        int n;

	        do {
	            System.out.print("Digite um número ímpar entre 3 e 11: ");
	            n = en.nextInt();
	        } while (n < 3 || n > 11 || n % 2 == 0);

	        int[][] matriz = new int[n][n];

	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                System.out.print("Digite o valor da posição [" + i + "][" + j + "]: ");
	                matriz[i][j] = en.nextInt();
	            }
	        }
 
	        try {
	            FileWriter fw = new FileWriter("matriz.txt");
	            PrintWriter pw = new PrintWriter(fw);
	            pw.println(n); 
	            for (int i = 0; i < n; i++) {
	                for (int j = 0; j < n; j++) {
	                    pw.print(matriz[i][j] + " ");
	                }
	                pw.println();
	            }
	            pw.close();
	            System.out.println("\nMatriz gravada em 'matriz.txt'");
	        } catch (IOException e) {
	            System.out.println("Erro ao gravar arquivo: " + e.getMessage());
	        }

	        int[][] matrizArquivo = null;
	        try {
	            FileReader fr = new FileReader("matriz.txt");
	            Scanner arq = new Scanner(fr);

	            int tamanho = arq.nextInt();
	            matrizArquivo = new int[tamanho][tamanho];

	            for (int i = 0; i < tamanho; i++) {
	                for (int j = 0; j < tamanho; j++) {
	                    matrizArquivo[i][j] = arq.nextInt();
	                }
	            }
	            arq.close();
	            System.out.println("\nMatriz lida do arquivo:");
	            for (int i = 0; i < tamanho; i++) {
	                for (int j = 0; j < tamanho; j++) {
	                    System.out.print(matrizArquivo[i][j] + "\t");
	                }
	                System.out.println();
	            }
	        } catch (IOException e) {
	            System.out.println("Erro ao ler arquivo: " + e.getMessage());
	        }
		 en.close();
	 }
	}
