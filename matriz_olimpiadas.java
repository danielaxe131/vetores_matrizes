package atividades2;

import java.util.Scanner;
import java.io.*;

public class matriz_olimpiadas {
	 public static void main (String[]args) {
		 
	
		 Scanner en = new Scanner(System.in);
		 
		 System.out.print("Digite o número de atletas: ");
		 int N = en.nextInt();
		 
		 double[][] saltos = new double[N][5];
		 double[] medias = new double[N];
		 
		 for (int i = 0; i < N; i++) {
			 System.out.println("\nAtleta " + (i + 1));
			 	double soma = 0;
			 	double menor = Double.MAX_VALUE;
			 	
			 	for (int j = 0; j < 5; j++) {
			 		System.out.print("Digite o salto " + (j + 1) + ": ");
			 		saltos[i][j] = en.nextDouble();
			 		soma += saltos[i][j];
			 		if (saltos[i][j] < menor) menor = saltos[i][j];
			 	}	
			 	medias[i] = (soma - menor) / 4;
			 	System.out.printf("Média do atleta %d: %.2f\n", i + 1, medias[i]);
		 }
		 
		 try {
			 FileWriter fw = new FileWriter("saltos.txt");
			 PrintWriter pw = new PrintWriter(fw);
			 
			 pw.println(N);
			 for (int i = 0; i < N; i++) {
				 for (int j = 0; j < 5; j++) {
					 pw.print(saltos[i][j] + " ");
				 }
				 pw.println();
				 pw.println(medias[i]);
			 }
			 
			 pw.close();
			 System.out.println("\nDados gravados em 'saltos.txt'");
		 } catch (IOException e) {
			 System.out.println("Erro ao gravar arquivo: " + e.getMessage());
		 }
		
		 try {
			 FileReader fr = new FileReader("saltos.txt");
			 Scanner arq = new Scanner(fr);
			 
			 int totalAtletas = arq.nextInt();
			 double[][] saltosArq = new double[totalAtletas][5];
			 double[] mediasArq = new double[totalAtletas];
			 	
			 for (int i = 0; i < totalAtletas; i++) {
				 for (int j = 0; j < 5; j++) {
					 saltosArq[i][j] = arq.nextDouble();
				 	}
				 mediasArq[i] = arq.nextDouble();
			 }
			 arq.close();
			 
			 System.out.println("\nResultados dos atletas:");
			 for (int i = 0; i < totalAtletas; i++) {
				 System.out.print("Atleta " + (i + 1) + " saltos: ");
				 for (int j = 0; j < 5; j++) {
					 System.out.print(saltosArq[i][j] + " ");
				 }
				 System.out.printf("Media: "+mediasArq[i]+"\n");
			 }
			 
			 double maiorMedia = mediasArq[0], menorMedia = mediasArq[0];
			 for (int i = 1; i < totalAtletas; i++) {
				 if (mediasArq[i] > maiorMedia) maiorMedia = mediasArq[i];
				 if (mediasArq[i] < menorMedia) menorMedia = mediasArq[i];
			 }
			 System.out.printf("\nMédia do campeão: %.2f\n", maiorMedia);
			 System.out.printf("Média do último lugar: %.2f\n", menorMedia);
			 
		 } catch (IOException e) {
			 System.out.println("Erro ao ler arquivo: " + e.getMessage());
		 }
		 
		 
		 en.close();
	 }
	}
