package Objetos;
import java.io.*;
import java.util.ArrayList;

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

    public ArrayList<String> ler() {

        ArrayList<String> linhas = new ArrayList<>();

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

    public ArrayList<String> procurar(String entrada) {

        ArrayList<String> resultados = new ArrayList<>();

        for (String linha : ler()) {

            if (linha.toLowerCase().contains(entrada.toLowerCase())) {
                resultados.add(linha);
            }
        }

        return resultados;
    }
}
