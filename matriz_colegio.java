package atividades2;
import java.util.Scanner;
import java.io.*;

public class matriz_colegio {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite o numero de alunos: ");
        int N = en.nextInt();
        en.nextLine(); 

        String[] nomes = new String[N];
        double[][] notas = new double[N][2];

        for (int i = 0; i < N; i++) {
            System.out.print("Digite o nome do aluno " + (i + 1) + ": ");
            nomes[i] = en.nextLine();
            for (int j = 0; j < 2; j++) {
                System.out.print("Digite a nota " + (j + 1) + " do aluno " + nomes[i] + ": ");
                notas[i][j] = en.nextDouble();
            }
            en.nextLine();
        }

        try {
            FileWriter fw = new FileWriter("alunos.txt");
            PrintWriter pw = new PrintWriter(fw);

            pw.println(N);
            for (int i = 0; i < N; i++) {
                pw.println(nomes[i]);
                pw.println(notas[i][0] + " " + notas[i][1]);
            }
            pw.close();
            System.out.println("\nDados gravados em 'alunos.txt'");
        } catch (IOException e) {
            System.out.println("Erro ao gravar arquivo: " + e.getMessage());
        }

        try {
            FileReader fr = new FileReader("alunos.txt");
            Scanner arq = new Scanner(fr);

            int totalAlunos = arq.nextInt();
            arq.nextLine(); 

            String[] nomesArq = new String[totalAlunos];
            double[][] notasArq = new double[totalAlunos][2];

            for (int i = 0; i < totalAlunos; i++) {
                nomesArq[i] = arq.nextLine();
                notasArq[i][0] = arq.nextDouble();
                notasArq[i][1] = arq.nextDouble();
                if (arq.hasNextLine()) arq.nextLine(); 
            }
            arq.close();

            System.out.println("\nAlunos e suas notas:");
            for (int i = 0; i < totalAlunos; i++) {
                System.out.printf("%s: %.2f, %.2f\n", nomesArq[i], notasArq[i][0], notasArq[i][1]);
            }

            double[] medias = new double[totalAlunos];
            for (int i = 0; i < totalAlunos; i++) {
                medias[i] = (notasArq[i][0] + notasArq[i][1]) / 2;
            }
            double maiorNota = notasArq[0][0], menorNota = notasArq[0][0];
            String alunoMaiorNota = nomesArq[0], alunoMenorNota = nomesArq[0];
            for (int i = 0; i < totalAlunos; i++) {
                for (int j = 0; j < 2; j++) {
                    if (notasArq[i][j] > maiorNota) { maiorNota = notasArq[i][j]; alunoMaiorNota = nomesArq[i]; }
                    if (notasArq[i][j] < menorNota) { menorNota = notasArq[i][j]; alunoMenorNota = nomesArq[i]; }
                }
            }

            double maiorMedia = medias[0], menorMedia = medias[0];
            String alunoMaiorMedia = nomesArq[0], alunoMenorMedia = nomesArq[0];
            for (int i = 0; i < totalAlunos; i++) {
                if (medias[i] > maiorMedia) { maiorMedia = medias[i]; alunoMaiorMedia = nomesArq[i]; }
                if (medias[i] < menorMedia) { menorMedia = medias[i]; alunoMenorMedia = nomesArq[i]; }
            }

            double somaTurma = 0;
            for (double m : medias) somaTurma += m;
            double mediaTurma = somaTurma / totalAlunos;

            System.out.printf("\nMedia geral da turma: "+mediaTurma+"\n");
            System.out.println("\nAlunos acima da media geral:");
            for (int i = 0; i < totalAlunos; i++) {
                if (medias[i] > mediaTurma) System.out.println(nomesArq[i]);
            }
            System.out.println("\nAlunos abaixo da media geral:");
            for (int i = 0; i < totalAlunos; i++) {
                if (medias[i] < mediaTurma) System.out.println(nomesArq[i]);
            }

            System.out.printf("\nMaior nota: %.2f (%s)\n", maiorNota, alunoMaiorNota);
            System.out.printf("Menor nota: %.2f (%s)\n", menorNota, alunoMenorNota);
            System.out.printf("Maior média: %.2f (%s)\n", maiorMedia, alunoMaiorMedia);
            System.out.printf("Menor média: %.2f (%s)\n", menorMedia, alunoMenorMedia);

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }

        en.close();
    }
}
