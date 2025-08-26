package atividades2;

import java.util.Scanner;

public class separa_palavras_vetor {
    public static void main(String[] args) {

        Scanner en = new Scanner(System.in);

        String palavras = "daniel;pedro;rodrigo;manuela";
        char separa_carac[] = palavras.toCharArray();

        String[] vetor = new String[20]; 
        String palavraAtual = "";
        int k = 0; 

        for (int x = 0; x < separa_carac.length; x++) {
            if (separa_carac[x] != ';') {
                palavraAtual += separa_carac[x];
            } else {
                vetor[k] = palavraAtual; 
                palavraAtual = "";       
                k++;                     
            }
        }

        if (!palavraAtual.equals("")) {
            vetor[k] = palavraAtual;
            k++;
        }

        for (int i = 0; i < k; i++) {
            System.out.println(vetor[i]);
        }

        en.close();
    }
}
