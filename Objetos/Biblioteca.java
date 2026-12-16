package Objetos;
import java.util.ArrayList;
import java.util.List;

import Objetos.Pessoa.Cliente;
import Objetos.Pessoa.Funcionario;;

public class Biblioteca{
    private String Nome;
    private List<Livro> livros;
    private List<Cliente> clientes;
    private List<Funcionario> funcionarios;

    public Biblioteca(String Nome){
        this.Nome = Nome;
        this.livros = new ArrayList<Livro>();
        this.clientes = new ArrayList<Cliente>();
        this.funcionarios = new ArrayList<Funcionario>();
    }

    public void addLivro(Livro Livro){
        Arquivo arquivolivros = new Arquivo("livros");
        //String Titulo,String Autor,String Edicao,String Secao,Boolean Fileira,Integer Coluna,Integer Ano    
        /*arquivolivros.escrever(
              Livro.getTitulo() + " , " 
            + Livro.getAutor() + " , " 
            + Livro.getEdicao() + " , " 
            + Livro.getSecao() + " , " 
            + Livro.getFileira() + " , " 
            + Livro.getColuna() + " , " 
            + Livro.getAno());*/
        arquivolivros.escrever(String.format("%1$s , %2$s , %3$s , %4$s , %5$s , %6$s , %7$s",Livro.getTitulo(),Livro.getAutor(),Livro.getEdicao(),Livro.getSecao(),Livro.getFileira(),Livro.getColuna(),Livro.getAno()));
        livros.add(Livro);
    }
    public void loadLivro(Livro Livro){
        livros.add(Livro);
    }

    public void addCliente(Pessoa.Cliente cliente){
        clientes.add(cliente);
    }

    public void loadCliente(Pessoa.Cliente cliente){
        clientes.add(cliente);
    }

    public void addFuncionario(Pessoa.Funcionario funcionario){
        funcionarios.add(funcionario);
    }
    
    public void escreverFuncionario(Pessoa.Funcionario funcionario){
        Arquivo arquivoregistro = new Arquivo("registro");
        arquivoregistro.escrever(
              funcionario.getNome() + " , " 
            + funcionario.getIdade() + " , " 
            + funcionario.getSenha() + " , " 
            + funcionario.getFuncao() + " , " 
            + funcionario.getSalario());
        //        João , 30 , 25000 , funcionario , 10000
        funcionarios.add(funcionario);
    }
    public void loadFuncionario(Pessoa.Funcionario funcionario){
        funcionarios.add(funcionario);
    }

    public void delLivro(String Nome){
        livros.removeIf(l -> l.getTitulo().equals(Nome));
    }

    public void delFuncionario(String Nome){
        for (Funcionario i : funcionarios){
            if(i.getNome() == Nome){
                livros.remove(i);
            }
        }
    }

    public void delCliente(String Nome){
        for (Cliente i : clientes){
            if(i.getNome() == Nome){
                livros.remove(i);
            }
        }
    }

public Livro getLivro(String Nome) {
    for (Livro livro : livros) {
        if (livro.getTitulo().equalsIgnoreCase(Nome)) {
            return livro;
        }
    }
    return null;
}

public List<Livro> getLivros() {
    return livros;
}

}