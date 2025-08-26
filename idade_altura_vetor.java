package atividades2;

import java.util.Scanner;

public class idade_altura_vetor {
	 public static void main (String[]args) {
		 
		 Scanner en = new Scanner(System.in);
	       int[] idades = new int[30];
	        double[] alturas = new double[30];

	        for (int i = 0; i < 30; i++) {
	            System.out.print("Digite a idade do aluno " + (i + 1) + ": ");
	            idades[i] = en.nextInt();
	            System.out.print("Digite a altura do aluno " + (i + 1) + ": ");
	            alturas[i] = en.nextDouble();
	        }

	        double somaAltura = 0;
	        for (int i = 0; i < 30; i++) {
	            somaAltura += alturas[i];
	        }
	        double mediaAltura = somaAltura / 30;

	        int count = 0;
	        for (int i = 0; i < 30; i++) {
	            if (idades[i] > 13 && alturas[i] < mediaAltura) {
	                count++;
	            }
	        }

	        System.out.println("\nNumero de alunos com mais de 13 anos e altura abaixo da media: " + count);

		 en.close();
	 }
	}
