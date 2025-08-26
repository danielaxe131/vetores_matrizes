package atividades2;
import java.util.Scanner;
public class transposiçao_caracter_vetor {
 public static void main (String[]args) {
	 
	 Scanner en = new Scanner(System.in);
	 
	 System.out.print("Digite uma palavra para ser transposta");
	 String palavra = en.next();
	 
	 char trans_palavra[] =palavra.toCharArray();
	 
	 for (int x= 0 ; x<palavra.length(); x++) {
		 System.out.println(" vetor "+(x+1)+"° :"+trans_palavra[x]);
	 }
	 
	 en.close();
 }
}
