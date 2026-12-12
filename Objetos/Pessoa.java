package Objetos;

import java.util.List;

interface regra {
    String getNome();
    Integer getIdade();
}

class Pessoa implements regra {
    private String nome;
    private int idade;
    //
    private String login;
    private String senha;
    //
    
    public Pessoa(String nome,int idade, String login, String senha){
        //
        this.nome = nome;
        this.idade = idade;
        this.login = login;
        this.senha = senha;
        //
    }

    public String getNome(){
        return this.nome;
    }
    public Integer getIdade(){
        return this.idade;
    }
    public  String getLogin(){
        return this.login;
    }
    public String getSenha(){
        return this.senha;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
}


public class Funcionario extends Pessoa{
    private String Funcao;
    private Integer Salario;

    public Funcionario(String Nome,Integer Idade,String Funcao, Integer Salario){
        this.Funcao = Funcao;
        this.Salario = Salario;
        super(Nome,Idade,"","");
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
        super(Nome,Idade,"","");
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
