package br.senai.sp.jandira.ds1t.avaliatorio.model.model;

import java.util.Scanner;

public class AvaliacaoDoAluno {
    String nomeAluno;
    double nota1;
    double nota2;
    double nota3;
    double nota4;
    double media;
    String situcao;

    public void ObterDados() {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Iniciando a avaliação...");
        System.out.print("Primeiro, digite seu nome: ");
        nomeAluno = leitor.nextLine();

        System.out.print("Agora, digite a primeira nota: ");
        nota1 = leitor.nextDouble();

        System.out.print("A segunda nota: ");
        nota2 = leitor.nextDouble();

        System.out.print("A terceita nota: ");
        nota3 = leitor.nextDouble();

        System.out.print("A quarta nota: ");
        nota4 = leitor.nextDouble();

        calcularNota();
    }

    public void calcularNota() {
        double SomaDasNotas = nota1 + nota2 + nota3 + nota4;
        media = SomaDasNotas / 4;

        if (media >= 5) {
            situcao = "Aprovado(a)";
        } else {
            situcao = "Reprovado(a)";
        }
        else {
            situcao = "Recuperação"
        }


        exibirResultado();
    }

    public void exibirResultado() {
        String mediaDecimal = String.format("%.2f", media);
        System.out.println("**********************");
        System.out.println("Nome do Aluno: " + nomeAluno);
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Nota 3: " + nota3);
        System.out.println("Nota 4: " + nota4);
        System.out.println("***********************");
        System.out.println("Media do aluno(a):" + media);
        System.out.println("O aluno(a), " + nomeAluno + ", está " + situcao);

    }
}
