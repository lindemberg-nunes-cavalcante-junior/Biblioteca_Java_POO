package Objetos;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca{
    private String Nome;
    private List<Livro> livros;
    private List<Cliente> clientes;
    private List<Funcionario> funcionarios;

    public Biblioteca(String Nome){
        this.Nome = Nome;
        this.livros = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
    }

    public void addLivro(Livro Livro){
        livros.add(Livro);
    }

    public void addCliente(Cliente cliente){
        clientes.add(cliente);
    }

    public void addFuncionario(Funcionario funcionario){
        funcionarios.add(funcionario);
    }

    public void delLivro(String Nome){
        for (Livro i : livros){
            if(i.getTitulo() == Nome){
                livros.remove(i);
            }
        }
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

}