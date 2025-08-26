package atividades2;

import java.util.Scanner;

public class vetor_com_grafico {
	 public static void main (String[]args) {
		 
		 Scanner en = new Scanner(System.in);
		 
		 final int N = 5;
		 int[] valores = new int[N];
		 
		 for (int i = 0; i < N; i++) {
			 int valor;
			 do {
				 System.out.print("Digite o valor " + (i + 1) + " (0 a 20): ");
				 valor = en.nextInt();
				 	if (valor < 0 || valor > 20) {
				 		System.out.println("Valor inválido! Tente novamente.");
				 	}
			 } while (valor < 0 || valor > 20);
			 valores[i] = valor;
	        	}

		 System.out.println("\nGráfico:");
		 for (int i = 0; i < N; i++) {
			 System.out.print(valores[i] + ": ");
			 for (int j = 0; j < valores[i]; j++) {
				 System.out.print("#");
	            }	
	            System.out.println();
	        }	
		 
		 	en.close();
	 }
	}	
	