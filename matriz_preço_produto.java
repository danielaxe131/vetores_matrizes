package atividades2;
import java.util.Scanner;
import java.io.*;

public class matriz_preço_produto {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        final int PRODUTOS = 5;
        final int SUPERMERCADOS = 5;
        double[][] precos = new double[PRODUTOS][SUPERMERCADOS];

        for (int i = 0; i < PRODUTOS; i++) {
            for (int j = 0; j < SUPERMERCADOS; j++) {
                System.out.print("Digite o preço do produto " + (i + 1) + " no supermercado " + (j + 1) + ": ");
                precos[i][j] = en.nextDouble();
            }
        }

        try {
            FileWriter fw = new FileWriter("precos.txt");
            PrintWriter pw = new PrintWriter(fw);

            pw.println(PRODUTOS + " " + SUPERMERCADOS);
            for (int i = 0; i < PRODUTOS; i++) {
                for (int j = 0; j < SUPERMERCADOS; j++) {
                    pw.print(precos[i][j] + " ");
                }
                pw.println();
            }

            pw.close();
            System.out.println("\nPreços gravados em 'precos.txt'");
        } catch (IOException e) {
            System.out.println("Erro ao gravar arquivo: " + e.getMessage());
        }

        double[][] precosArquivo = new double[PRODUTOS][SUPERMERCADOS];
        try {
            FileReader fr = new FileReader("precos.txt");
            Scanner arq = new Scanner(fr);

            int produtos = arq.nextInt();
            int supermercados = arq.nextInt();

            for (int i = 0; i < produtos; i++) {
                for (int j = 0; j < supermercados; j++) {
                    precosArquivo[i][j] = arq.nextDouble();
                }
            }
            arq.close();

            System.out.println("\nPreços lidos do arquivo:");
            for (int i = 0; i < produtos; i++) {
                System.out.print("Produto " + (i + 1) + ": ");
                for (int j = 0; j < supermercados; j++) {
                    System.out.print(precosArquivo[i][j] + "\t");
                }
                System.out.println();
            }

            System.out.println("\nMédia de preço por produto:");
            for (int i = 0; i < produtos; i++) {
                double soma = 0;
                for (int j = 0; j < supermercados; j++) {
                    soma += precosArquivo[i][j];
                }
                System.out.printf("Produto %d: %.2f\n", i + 1, soma / supermercados);
            }

            System.out.println("\nSoma de preços por supermercado:");
            double[] somaSuper = new double[supermercados];
            for (int j = 0; j < supermercados; j++) {
                double soma = 0;
                for (int i = 0; i < produtos; i++) {
                    soma += precosArquivo[i][j];
                }
                somaSuper[j] = soma;
                System.out.printf("Supermercado"+(j+1)+": "+soma+"\n");
            }

            double min = somaSuper[0], max = somaSuper[0];
            int idxMin = 0, idxMax = 0;
            for (int j = 1; j < supermercados; j++) {
                if (somaSuper[j] < min) { min = somaSuper[j]; idxMin = j; }
                if (somaSuper[j] > max) { max = somaSuper[j]; idxMax = j; }
            }
            System.out.printf("\nSupermercado mais barato: "+(idxMin+1)+", Total: "+min+"\n");
            System.out.printf("Supermercado mais caro: "+(idxMax+1)+", Total: "+max+"\n");

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }

        en.close();
    }
}
