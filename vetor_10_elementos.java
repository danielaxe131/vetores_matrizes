package atividades2;

import java.util.Scanner;

public class vetor_10_elementos {
	 public static void main (String[]args) {

		 Scanner en = new Scanner(System.in);
		 
		 int[] vetor1 = new int[10];
		 int[] vetor2 = new int[10];
		 int[] vetor3 = new int[20];
		 
		 System.out.println("Digite os 10 elementos do vetor 1:");
		 for (int i = 0; i < 10; i++) {
			 vetor1[i] = en.nextInt();
		 }
		 
		 System.out.println("Digite os 10 elementos do vetor 2:");
		 for (int i = 0; i < 10; i++) {
			 vetor2[i] = en.nextInt();
		 	}
		 
		 for (int i = 0; i < 10; i++) {
			 vetor3[i * 2] = vetor1[i];      
			 vetor3[i * 2 + 1] = vetor2[i];   
		 	}
		 System.out.println("\nVetor intercalado:");
		 for (int i = 0; i < 20; i++) {
			 System.out.print(vetor3[i] + " ");
		 }
		en.close(); 
	 }	
	}	
	
	