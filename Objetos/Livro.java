package Objetos;

public class Livro {
    private String Titulo;
    private String Autor;
    private String Edicao;
    private String Secao;
    private Boolean Fileira;
    private Integer Coluna;
    private Integer Ano;

    public Livro(String Titulo,String Autor,String Edicao,String Secao,Boolean Fileira,Integer Coluna,Integer Ano){
        this.Titulo = Titulo;
        this.Autor = Autor;
        this.Edicao = Edicao;
        this.Secao = Secao;
        this.Fileira = Fileira;
        this.Coluna = Coluna;
        this.Ano = Ano;
    }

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
}
