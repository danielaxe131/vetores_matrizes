package atividades2;
import java.util.Scanner;

public class par_impar_vetor {
	public static void main(String[] args) {
		
		Scanner en = new Scanner (System.in);
		
		int [] num= new int [20];		
		int [] par = new int[20];		
		int [] impar = new int[20];
		
		int k_par = 0;
		int k_impar = 0;
		
		for (int x = 0; x<num.length;x++) {
			num[x]=en.nextInt();
			if ((num[x]%2)==0) {
				par[k_par]=num[x];
				k_par++;
			}else {
				impar[k_impar]=num[x];
				k_impar++;
			}	
		}
		for(int x = 0 ; x<num.length; x++) {
			System.out.println("numeros: "+num[x]);
		}
		for(int x = 0 ; x<k_par; x++) {
			System.out.println("par: "+par[x]);
		}
		for(int x = 0 ; x<k_impar; x++) {
			System.out.println("impar: "+impar[x]);
		}
    
		en.close();
	}

}