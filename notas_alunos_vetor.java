package atividades2;
import java.util.Scanner;
public class notas_alunos_vetor {
	public static void main(String[] args) {
		
		Scanner en = new Scanner(System.in);

		int[] idades = new int[5];
		double[] alturas = new double[5];

		for (int i = 0; i < 5; i++) {
			System.out.print("Digite a idade da pessoa " + (i + 1) + ": ");
			idades[i] = en.nextInt();
			System.out.print("Digite a altura da pessoa " + (i + 1) + ": ");
			alturas[i] = en.nextDouble();
		}
		
		System.out.println("\nIdades e alturas na ordem inversa:");
		for (int i = 4; i >= 0; i--) {
			System.out.println("Idade: " + idades[i] + ", Altura: " + alturas[i]);
		}
			
		int maisVelho = idades[0], maisNovo = idades[0];
		double maisAlto = alturas[0], maisBaixo = alturas[0];
		int indiceMaisVelho = 0, indiceMaisNovo = 0, indiceMaisAlto = 0, indiceMaisBaixo = 0;
		
		for (int i = 1; i < 5; i++) {
			if (idades[i] > maisVelho) { maisVelho = idades[i]; indiceMaisVelho = i; }
			if (idades[i] < maisNovo) { maisNovo = idades[i]; indiceMaisNovo = i; }
			if (alturas[i] > maisAlto) { maisAlto = alturas[i]; indiceMaisAlto = i; }
			if (alturas[i] < maisBaixo) { maisBaixo = alturas[i]; indiceMaisBaixo = i; }
		}
		
		System.out.println("\nMais velho: Idade = " + idades[indiceMaisVelho] + ", Altura = " + alturas[indiceMaisVelho]);
		System.out.println("Mais novo: Idade = " + idades[indiceMaisNovo] + ", Altura = " + alturas[indiceMaisNovo]);
		System.out.println("Mais alto: Idade = " + idades[indiceMaisAlto] + ", Altura = " + alturas[indiceMaisAlto]);
		System.out.println("Mais baixo: Idade = " + idades[indiceMaisBaixo] + ", Altura = " + alturas[indiceMaisBaixo]);
		
		double mediaIdade = 0, mediaAltura = 0;
		for (int i = 0; i < 5; i++) {
			mediaIdade += idades[i];
			mediaAltura += alturas[i];
		}
		mediaIdade /= 5;
		mediaAltura /= 5;
		
		System.out.println("\nMédia de idade: " + mediaIdade);
		System.out.println("Média de altura: " + mediaAltura);
		
		System.out.println("\nPessoas abaixo da média:");
		for (int i = 0; i < 5; i++) {
			if (idades[i] < mediaIdade || alturas[i] < mediaAltura) {
					System.out.println("Idade = " + idades[i] + ", Altura = " + alturas[i]);
		            	}
		        }	
		System.out.println("\nPessoas acima da média:");
			for (int i = 0; i < 5; i++) {
				if (idades[i] > mediaIdade || alturas[i] > mediaAltura) {
					System.out.println("Idade = " + idades[i] + ", Altura = " + alturas[i]);
		            	}
		        }	
			
	 en.close();

	}

}
