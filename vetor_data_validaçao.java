package atividades2;
import java.util.Scanner;

public class vetor_data_validaçao {
    public static void main(String[] args) {

        Scanner en = new Scanner(System.in);
        int[] data = new int[3];
        String entrada;
        boolean valido = false;

        do {
            System.out.println("Digite a data no formato dd/mm/aaaa:");
            entrada = en.next();

            if (entrada.length() == 10 && entrada.charAt(2) == '/' && entrada.charAt(5) == '/') {

                int dia = (entrada.charAt(0) - '0') * 10 + (entrada.charAt(1) - '0');
                int mes = (entrada.charAt(3) - '0') * 10 + (entrada.charAt(4) - '0');
                int ano = (entrada.charAt(6) - '0') * 1000
                        + (entrada.charAt(7) - '0') * 100
                        + (entrada.charAt(8) - '0') * 10
                        + (entrada.charAt(9) - '0');

                if (mes >= 1 && mes <= 12) {
                    int[] diasMes = {31,28,31,30,31,30,31,31,30,31,30,31};

                    if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
                        diasMes[1] = 29;
                    }

                    if (dia >= 1 && dia <= diasMes[mes-1]) {
                        valido = true;
                        data[0] = dia;
                        data[1] = mes;
                        data[2] = ano;
                    } else {
                        System.out.println("Dia inválido! Tente novamente.");
                    }
                } else {
                    System.out.println("Mês inválido! Tente novamente.");
                }

            } else {
                System.out.println("Formato inválido! Use dd/mm/aaaa.");
            }

        } while (!valido);

        System.out.println("Data válida:");
        System.out.println("Dia: " + data[0]);
        System.out.println("Mês: " + data[1]);
        System.out.println("Ano: " + data[2]);

        en.close();
    }
}
