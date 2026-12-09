package Objetos;

import java.util.List;

interface regra {
    String getNome();
    Integer getIdade();
}

class Pessoa implements regra {
    private String Nome;
    private Integer Idade;

    public Pessoa(String Nome,Integer Idade){
        this.Nome = Nome;
        this.Idade = Idade;
    }

    public String getNome(){
        return Nome;
    }

    public Integer getIdade(){
        return Idade;
    }

    public void setIdade(Integer idade) {
        Idade = idade;
    }

    public void setNome(String nome) {
        Nome = nome;
    }
}


public class Funcionario extends Pessoa{
    private String Funcao;
    private Integer Salario;

    public Funcionario(String Nome,Integer Idade,String Funcao, Integer Salario){
        this.Funcao = Funcao;
        this.Salario = Salario;
        super(Nome,Idade);
    }

    public String getFuncao(){
        return Funcao;
    }

    public Integer getSalario(){
        return Salario;
    }

    public void setFuncao(String funcao) {
        Funcao = funcao;
    }

    public void setSalario(Integer salario) {
        Salario = salario;
    }
}

public class Cliente extends Pessoa{
    private Boolean Atrasado;
    private List<Livro> emprestimos;

    public Cliente(String Nome,Integer Idade){
        super(Nome,Idade);
    }

    public void setAtrasado(Boolean atrasado) {
        Atrasado = atrasado;
    }

    public void setEmprestimos(List<Livro> emprestimos) {
        this.emprestimos = emprestimos;
    }

    public Boolean getAtrasado(){
        return Atrasado;
    }

    public void emprestimos(Livro emprestimo){
        emprestimos.add(emprestimo);
    }

}
