package Objetos;
public class testes {

    public static void main(String[] args) {

        Arquivo arquivo = new Arquivo("registro");
        //arquivo.escrever("Rogerio 25000 funcionario");
        
        System.out.println("\n=== RESULTADO DA PESQUISA ===");
        String entrada = "funcionario";

        for (String resultado : arquivo.procurar(entrada)) {
            System.out.println(resultado);
        }
    }
}
