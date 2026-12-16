package Objetos;

public record Livro(String Titulo, String Autor, String Edicao, String Secao, Boolean Fileira, Integer Coluna, Integer Ano) {

    public String getTitulo(){
        return Titulo;
    }
    public String getAutor(){
        return Autor;
    }
    public String getEdicao(){
        return Edicao;
    }
    public String getSecao(){
        return Secao;
    }
    public Boolean getFileira(){
        return Fileira;
    }
    public Integer getColuna(){
        return Coluna;
    }
    public Integer getAno(){
        return Ano;
    }

    public Livro getLivro(){
        return this;
    }
}
