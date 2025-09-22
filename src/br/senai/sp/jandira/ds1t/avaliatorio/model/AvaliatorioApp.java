package br.senai.sp.jandira.ds1t.avaliatorio.model;

import br.senai.sp.jandira.ds1t.avaliatorio.model.model.AvaliacaoDoAluno;

public class AvaliatorioApp {
    public static void main(String[] args) {
        System.out.println("Iniciando Programa....");

        AvaliacaoDoAluno avaliacao= new AvaliacaoDoAluno();
        avaliacao.ObterDados();
    }
}
