package main;

import pessoas.Aluno;
import pessoas.Professor;
import sistema.Secretaria;

public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("João", "123456789", "Ciência da Computação", 3);
        Professor professor = new Professor("Maria", "987654321", "Técnicas de Programação", "Mestre");
        Secretaria secretaria = new Secretaria();

        aluno.login();
        professor.login();

        aluno.mostrarDados();
        professor.mostrarDados();

        aluno.estudar();
        professor.ministrarAula();

        secretaria.cadastrarPessoa(aluno);
        secretaria.cadastrarPessoa(professor);

        secretaria.listarPessoas();
    }
}