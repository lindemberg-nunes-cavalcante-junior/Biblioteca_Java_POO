import java.io.IOException;
import java.util.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import Objetos.*;

public class Biblioteca{
    private String Nome;
    private List<Livro> livros;
    private List<Cliente> clientes;
    private List<Funcionario> funcionarios;

    public Biblioteca(String Nome){
        this.Nome = Nome;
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
}



public class Main {

    public static int login(Arquivo arquivo) throws IOException{
    BufferedReader login = new BufferedReader(new InputStreamReader(System.in));
    BufferedReader senha = new BufferedReader(new InputStreamReader(System.in));
    IO.println("Digite o seu login:");
    String user = login.readLine();
    IO.println("Digite o sua senha:");
    String pass = senha.readLine();
    String[] usuario = arquivo.procurar(user);
    if (usuario[1].equals(pass)){
        if(usuario[2].equals("admin")){
            return 1;
        }
        return 2;
    }
    return 0;
}

    public static void main() throws IOException{
        Arquivo arquivoregistro = new Arquivo("registro");
        Arquivo arquivolivros = new Arquivo("livros");
        char operation;
        int permissao;
        while (true){
            IO.println("----------------------------------------");
            System.out.println("Para interagir digite a opção:");
            System.out.println("1: Login");
            System.out.println("2: Registrar");
            operation = (char) System.in.read();
            char lixo;            
            while ((lixo = (char) System.in.read()) != '\n') {/*Deleta a sobra que da entrada*/}
            switch (operation) {
                case '1':
                    permissao = login(arquivoregistro);
                    while (operation != '0'){
                        if(permissao == 1){
                            System.out.println("Para interagir digite a opção:");
                            System.out.println("1: Registrar funcionario");
                            System.out.println("2: Listar livros");
                            System.out.println("3: Adicionar livro");
                            switch(operation){
                            case '1':
                                break;
                            default:
                                break;
                            }
                            //arquivo.escrever("Rogerio 25000 funcionario");
                        }        
                    }
                    break;
                case '2':
                    IO.println(operation + " funciona");
                    break;
                
                default:
                    IO.println(operation + " é uma opção invalida");
                    break;
            }

            
            //IO.println("----------------------------------------");
        }
    }
}
