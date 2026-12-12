package Objetos;
public class testes {

    public static void main(String[] args) {

        Arquivo arquivo = new Arquivo("registro");

        // Escrever
        //arquivo.escrever("Java é uma linguagem de programação");
        //arquivo.escrever("Python é uma linguagem de programação");
        //arquivo.escrever("Java utiliza orientação a objetos");
        //arquivo.escrever("C++ também utiliza orientação a objetos");

        // Ler
        //System.out.println("=== CONTEÚDO DO ARQUIVO ===");

        //for (String linha : arquivo.ler()) {
        //    System.out.println(linha);
        //}

        // Procurar
        System.out.println("\n=== RESULTADO DA PESQUISA ===");

        String entrada = "funcionario";

        for (String resultado : arquivo.procurar(entrada)) {
            System.out.println(resultado);
        }
    }
}
