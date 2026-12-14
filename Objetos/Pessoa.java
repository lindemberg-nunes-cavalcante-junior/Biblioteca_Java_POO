package Objetos;

import java.util.List;
import java.util.ArrayList;

interface regra {
    String getNome();
    Integer getIdade();
}

public class Pessoa implements regra {
    private String nome;
    private int idade;
    private String senha;

    public Pessoa(String nome, int idade, String senha) {
        this.nome = nome;
        this.idade = idade;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public String getSenha() {
        return senha;
    }

    public static class Funcionario extends Pessoa {
        private String Funcao;
        private Integer Salario;

        public Funcionario(String Nome, Integer Idade, String senha,
                           String Funcao, Integer Salario) {
            super(Nome, Idade, senha);
            this.Funcao = Funcao;
            this.Salario = Salario;
        }

        public String getFuncao() {
            return Funcao;
        }

        public Integer getSalario() {
            return Salario;
        }
    }

    public static class Cliente extends Pessoa {
        private Boolean Atrasado;
        private List<Livro> emprestimos;

        public Cliente(String Nome, Integer Idade, String senha) {
            super(Nome, Idade, senha);
            this.emprestimos = new ArrayList<>();
        }

        public Boolean getAtrasado() {
            return Atrasado;
        }

        public void setAtrasado(Boolean atrasado) {
            Atrasado = atrasado;
        }

        public void emprestimos(Livro emprestimo) {
            emprestimos.add(emprestimo);
        }
    }
}