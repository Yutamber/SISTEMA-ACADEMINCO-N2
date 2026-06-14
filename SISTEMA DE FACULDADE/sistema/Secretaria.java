package sistema;

import java.util.ArrayList;

import pessoas.Pessoa;

public class Secretaria {
    private ArrayList<Pessoa> pessoas;

    public Secretaria() {
        this.pessoas = new ArrayList<>();
    }

    public void cadastrarPessoa(Pessoa pessoa) {
        pessoas.add(pessoa);
        System.out.println("Pessoa cadastrada com sucesso.");
    }

    public void listarPessoas() {
        for (Pessoa p : pessoas) {
            p.mostrarDados();
        }
    }
}