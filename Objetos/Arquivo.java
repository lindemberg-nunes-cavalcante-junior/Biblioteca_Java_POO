package Objetos;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Arquivo {

    private String caminho;

    public Arquivo(String caminho) {
        this.caminho = caminho;
    }

    public void escrever(String conteudo) {

        try (FileWriter writer = new FileWriter(caminho, true)) {
            writer.write(conteudo + "\n");

        } catch (IOException e) {
            System.out.println("Erro ao escrever: " + e.getMessage());
        }
    }

    public List<String> ler() {

        List<String> linhas = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(caminho))) {

            String linha;

            while ((linha = reader.readLine()) != null) {
                linhas.add(linha);
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler: " + e.getMessage());
        }

        return linhas;
    }

    public String[] procurar(String entrada) {

        List<String> resultados = new ArrayList<>();

        for (String linha : ler()) {

            if (linha.toLowerCase().contains(entrada.toLowerCase())) {
                resultados.add(linha);
            }
        }
        String linha = resultados.get(0);
        String[] dados = linha.split(" , ");
        return dados;
    }
    public void remover(String entrada) {

        Arquivo arquivo = new Arquivo(this.caminho);
        List<String> linhas = arquivo.ler();

        boolean removido = false;

        for (int i = 0; i < linhas.size(); i++) {

            String[] dados = linhas.get(i).split("\\s+");

            if (dados[0].equalsIgnoreCase(entrada)) {
                linhas.remove(i);
                removido = true;
                break;
            }
        }

        if (removido) {

            try (FileWriter writer = new FileWriter("usuarios.txt", false)) {

                for (String linha : linhas) {
                    writer.write(linha + "\n");
                }

                System.out.println("Usuário removido com sucesso!");

            } catch (IOException e) {
                System.out.println("Erro ao remover: " + e.getMessage());
            }

        } else {
            System.out.println("Usuário não encontrado!");
        }
    }


}
