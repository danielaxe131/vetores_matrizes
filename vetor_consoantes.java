package atividades2;

import java.util.Scanner;

public class vetor_consoantes {
	public static void main (String args[]) {
		
		Scanner en = new Scanner(System.in);
		
		char [] letras = new char[10];
		char[]consoantes = new char[10];
		char []vogais = {'a', 'e', 'i', 'o', 'u'};
		
		boolean vogal;
		
		int k = 0 ;

		System.out.println("Digite Dez letras:");
		for (int x = 0 ; x<letras.length; x++) {
			letras[x] = Character.toLowerCase(en.next().charAt(0));	
			vogal=false;
				for(int j = 0; j<vogais.length; j++) {	 
					if (letras[x]==vogais[j]) {
						vogal=true;
					} 			
				}
			if(!vogal) {
				consoantes[k]= letras[x];
				k++;	
			}
		}
		
		for (int x = 0 ; x< k ; x++) {
			System.out.println("consoantes digitadas "+(x+1)+"° :"+consoantes[x]); 
		}	
			
		en.close();
	}
}
