package atividades2;
import java.util.Scanner;
import java.util.Random;

public class vetor_gerador_senha{
	public static void main(String[]args) {
		
        Scanner en = new Scanner(System.in);
        Random randit = new Random();

        int aleatorio = 0;
        int tamanho = 0;
        int x = 0;

        boolean par = false;
        boolean evogal = false;

        char[] alfabeto = "abcdefghijklmnopqrstuvwxyz".toCharArray();
        char[] vogais = "aeiou".toCharArray();

        System.out.println("Indique o tamanho da senha:");
        tamanho = en.nextInt();

        	if (tamanho <= 0 || tamanho >= alfabeto.length) {
            System.out.println("Tamanho inválido!");
            en.close();
            return;
        	}

        char[] senha = new char[tamanho];

        	if (tamanho % 2 == 0) {
            par = true;
        	}

        do {
            evogal = false;

            aleatorio = randit.nextInt(alfabeto.length);

            for (char v : vogais) {
                if (alfabeto[aleatorio] == v) {
                    evogal = true;
                    break;
                }
            }

            if (x == 0 && !evogal) {
                senha[x] = alfabeto[aleatorio];
                x++;
            }

            else if (par) {
                if (x % 2 == 0 && !evogal) { 
                    senha[x] = alfabeto[aleatorio];
                    x++;
                } else if (x % 2 != 0 && evogal) {
                    senha[x] = alfabeto[aleatorio];
                    x++;
                }
            }

            else {
                if (x == tamanho - 1 && !evogal) { 
                    senha[x] = alfabeto[aleatorio];
                    x++;
                } else if (x % 2 == 0 && !evogal) { 
                    senha[x] = alfabeto[aleatorio];
                    x++;
                } else if (x % 2 != 0 && evogal) {
                    senha[x] = alfabeto[aleatorio];
                    x++;
                }
            }

        } while (x < tamanho);

        System.out.print("Senha gerada: ");
        for (char c : senha) {
            System.out.print(c);
        }

        en.close();
    }
}