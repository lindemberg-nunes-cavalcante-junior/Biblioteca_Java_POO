import java.io.IOException;
import java.util.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import Objetos.*;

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
    public static void mainaddlivro(Biblioteca biblioteca) throws IOException{
        ArrayList<String> templivro = new ArrayList<>();
        BufferedReader ETlivro = new BufferedReader(new InputStreamReader(System.in));
        // Titulo, Autor, Edicao, Secao, Fileira, Coluna, Ano    
        System.out.println("Título do livro: ");
        String user = ETlivro.readLine();
        templivro.add(user);
        System.out.println("Autor: ");
        user = ETlivro.readLine();
        templivro.add(user);
        System.out.println("Edição: ");
        user = ETlivro.readLine();
        templivro.add(user);
        System.out.println("Seção: ");
        user = ETlivro.readLine();
        templivro.add(user);
        System.out.println("Fileira: ");
        user = ETlivro.readLine();
        templivro.add(user);
        System.out.println("Coluna 0 ou 1: ");
        user = ETlivro.readLine();
        templivro.add(user);
        System.out.println("Ano: ");
        user = ETlivro.readLine();
        templivro.add(user);
        biblioteca.addLivro(new Livro(
        templivro.get(0),
        templivro.get(1),
        templivro.get(2),
        templivro.get(3),
        templivro.get(4).equals("1"),
        Integer.parseInt(templivro.get(5)),
        Integer.parseInt(templivro.get(6))));
    }
    public static void main() throws IOException{
        Biblioteca biblioteca = new Biblioteca("IFRN");
        Arquivo arquivoregistro = new Arquivo("registro");
        Arquivo arquivolivros = new Arquivo("livros");
        ArrayList<String> linhas = arquivolivros.ler();
        ArrayList<String> livroArrayList = new ArrayList<>();
        for (String linha : linhas) {
            String[] livro = linha.split(" , ");
            for (String dado : livro) {
                //IO.println(dado);
                livroArrayList.add(dado);
            }

            biblioteca.loadLivro(new Livro(
                livroArrayList.get(0),
                livroArrayList.get(1),
                livroArrayList.get(2),
                livroArrayList.get(3),
                livroArrayList.get(4).equals("1"),
                Integer.parseInt(livroArrayList.get(5)),
                Integer.parseInt(livroArrayList.get(6))));
        }
        //IO.println(biblioteca.getLivro("Dom Casmurro").getEdicao());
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
                            operation = (char) System.in.read();
                            while ((lixo = (char) System.in.read()) != '\n') {/*Deleta a sobra que da entrada*/}
                            switch(operation){
                            case '1':
                                
                                break;
                            case '2':
                                IO.println();
                                IO.println("-------------------Livros na biblioteca-----------------");
                                IO.println();
                                for (String linha : linhas) {
                                        IO.print(linha);
                                }
                                IO.println();
                                IO.println();
                                IO.println();
                                break;
                            case '3':
                                mainaddlivro(biblioteca);
                                break;
                            default:
                                break;
                            }
                            //arquivo.escrever("Rogerio 25000 funcionario");
                        }        
                    }
                    break;
                case '2':
                    System.out.println("Para interagir digite a opção:");
                    System.out.println("1: Listar livros");
                    System.out.println("2: Adicionar livro");
                    break;
                
                default:
                    IO.println(operation + " é uma opção invalida");
                    break;
            }

            
            //IO.println("----------------------------------------");
        }
    }
}
