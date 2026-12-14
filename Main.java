import java.io.IOException;
import java.util.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import Objetos.*;

public class Main {
    public static int login(Arquivo arquivo) throws IOException {
        BufferedReader login = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader senha = new BufferedReader(new InputStreamReader(System.in));
        IO.println("Digite o seu login:");
        String user = login.readLine();
        IO.println("Digite o sua senha:");
        String pass = senha.readLine();
        String[] usuario = arquivo.procurar(user);
        if (usuario[2].equals(pass)) {
            if (usuario[3].equals("admin")) {
                return 1;
            } else if (usuario[3].equals("funcionario")) {
                return 2;
            } else {
                return 3;
            }
        }
        return 0;
    }

    public static void mainstartPessoa(Biblioteca biblioteca, Arquivo arquivo) throws IOException {
        ArrayList<String> temppessoa = arquivo.ler();
        for (String linha : temppessoa) {
            String[] dados = linha.split(" , ");
            if (dados.length >= 4) {
                if (dados[3].equalsIgnoreCase("funcionario") || dados[3].equalsIgnoreCase("admin")) {
                    biblioteca.addFuncionario(
                            new Pessoa.Funcionario(dados[0], Integer.parseInt(dados[1]), dados[2], dados[3],
                                    Integer.parseInt(dados[4])));

                }
            } else {
                biblioteca.addCliente(new Pessoa.Cliente(dados[0], Integer.parseInt(dados[1]), dados[2]));
            }
        }
    }

    public static void mainaddlivro(Biblioteca biblioteca) throws IOException {
        ArrayList<String> templivro = new ArrayList<>();
        BufferedReader ETlivro = new BufferedReader(new InputStreamReader(System.in));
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

    public static void listarLivros(Biblioteca biblioteca){
        for (Livro livro : biblioteca.getLivros()) {
                IO.println(livro.getTitulo()  + "-" + livro.getEdicao() + "-" +livro.getAutor());
        }
    }

    public static void main() throws IOException {
        Scanner scanner = new Scanner(System.in);

        Biblioteca biblioteca = new Biblioteca("IFRN");
        Arquivo arquivoregistro = new Arquivo("registro");
        Arquivo arquivolivros = new Arquivo("livros");
        mainstartPessoa(biblioteca, arquivoregistro);
        ArrayList<String> linhas = arquivolivros.ler();
        ArrayList<String> livroArrayList = new ArrayList<>();
        for (String linha : linhas) {
            String[] livro = linha.split(" , ");
            for (String dado : livro) {
                livroArrayList.add(dado);
            }

            IO.println(livroArrayList);

            biblioteca.loadLivro(new Livro(
                    livroArrayList.get(0),
                    livroArrayList.get(1),
                    livroArrayList.get(2),
                    livroArrayList.get(3),
                    livroArrayList.get(4).equals("1"),
                    Integer.parseInt(livroArrayList.get(5)),
                    Integer.parseInt(livroArrayList.get(6))));
                    livroArrayList.removeAll(livroArrayList);

        }
        char operation;
        char operation2;
        int permissao;
        while (true) {
            IO.println("----------------------------------------");
            System.out.println("Para interagir digite a opção:");
            System.out.println("1: Login");
            System.out.println("2: Registrar");
            operation = (char) System.in.read();
            char lixo;
            while ((lixo = (char) System.in.read()) != '\n') {
                /* Deleta a sobra que da entrada */}
            switch (operation) {
                case '1':
                    permissao = login(arquivoregistro);
                    while (operation != '0') {
                        switch (permissao) {
                            case 1:
                                System.out.println("Para interagir digite a opção:");
                                System.out.println("1: Registrar funcionario");
                                System.out.println("2: Listar livros");
                                System.out.println("3: Adicionar livro");
                                System.out.println("4: Editar Livro");
                                System.out.println("5: Excluir Livro");
                                operation = (char) System.in.read();
                                while ((lixo = (char) System.in.read()) != '\n') {
                                    /* Deleta a sobra que da entrada */}
                                switch (operation) {
                                    case '1':
                                        ArrayList<String> tempFunc = new ArrayList<>();
                                        BufferedReader Etfunc = new BufferedReader(new InputStreamReader(System.in));
                                        System.out.println("Nome do funcionario: ");
                                        String user = Etfunc.readLine();
                                        tempFunc.add(user);
                                        System.out.println("Idade do funcionario: ");
                                        user = Etfunc.readLine();
                                        tempFunc.add(user);
                                        System.out.println("Senha: ");
                                        user = Etfunc.readLine();
                                        tempFunc.add(user);
                                        user = "funcionario";
                                        tempFunc.add(user);
                                        System.out.println("Salario do funcionario: ");
                                        user = Etfunc.readLine();
                                        tempFunc.add(user);
                                        biblioteca.escreverFuncionario(
                                                new Pessoa.Funcionario(tempFunc.get(0),
                                                        Integer.parseInt(tempFunc.get(1)),
                                                        tempFunc.get(2), tempFunc.get(3),
                                                        Integer.parseInt(tempFunc.get(4))));
                                        break;
                                    case '2':
                                        IO.println();
                                        IO.println("-------------------Livros na biblioteca-----------------");
                                        IO.println();
                                        listarLivros(biblioteca);
                                        IO.println();
                                        IO.println();
                                        IO.println();
                                        break;
                                    case '3':
                                        mainaddlivro(biblioteca);
                                        break;
                                    case '5':
                                        IO.println();
                                        IO.println("-------------------Digite o Nome do Livro-----------------");
                                        IO.println();
                                        String nome = scanner.next();
                                        biblioteca.delLivro(nome);
                                        arquivolivros.remover(nome);
                                        IO.println();
                                        IO.println();
                                        IO.println();
                                        break;
                                    default:
                                        break;
                                }
                                break;
                            case 2:
                                System.out.println("Para interagir digite a opção:");
                                System.out.println("1: Listar livros");
                                System.out.println("2: Adicionar livro");
                                operation2 = (char) System.in.read();
                                while ((lixo = (char) System.in.read()) != '\n') {
                                    /* Deleta a sobra que da entrada */}
                                switch (operation2) {
                                    case '1':
                                        IO.println("-------------------Livros na biblioteca-----------------");
                                        IO.println();
                                        listarLivros(biblioteca);
                                        IO.println();
                                        IO.println();
                                        IO.println();
                                        break;
                                    case '2':
                                        mainaddlivro(biblioteca);
                                        break;
                                    default:
                                        System.out.println("Listando os livros da biblioteca");
                                        IO.println("-------------------Livros na biblioteca-----------------");
                                        IO.println();
                                        listarLivros(biblioteca);
                                        IO.println();
                                        IO.println();
                                        IO.println();
                                        break;
                                }
                        }
                    }

                    break;
                case '2':
                    ArrayList<String> tempUser = new ArrayList<>();
                    BufferedReader Etuser = new BufferedReader(new InputStreamReader(System.in));
                    System.out.println("Nome do usuário: ");
                    String user = Etuser.readLine();
                    tempUser.add(user);
                    System.out.println("Idade do usuário: ");
                    user = Etuser.readLine();
                    tempUser.add(user);
                    System.out.println("Digite sua senha: ");
                    user = Etuser.readLine();
                    tempUser.add(user);
                    biblioteca.addCliente(
                            new Pessoa.Cliente(tempUser.get(0),
                                    Integer.parseInt(tempUser.get(1)),
                                    tempUser.get(2)));
                    break;
                default:
                    IO.println(operation + " é uma opção invalida");
                    break;
            }

            // IO.println("----------------------------------------");
        }
    }
}
