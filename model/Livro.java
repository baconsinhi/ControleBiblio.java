package model;

public class Livro {

    private String titulo;
    private String autor;
    private String editora;
    private String dataPub;
    private String genero;
    private boolean disponivel;

    //CONSTRUTOR
    public Livro (String titulo, String autor) {

        this.titulo = titulo;
        this.autor = autor;
    }

    //Contrutor vazio
    public Livro() {
        this.disponivel = true;

    }

    //Getters e Setters

    public String getTitulo() {
        return this.titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return this.autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditora() {
        return this.editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getDataPub() {
        return this.dataPub;
    }

    public void setDataPub(String dataPub) {
        this.dataPub = dataPub;
    }

    public String getGenero() {
        return this.genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public boolean isDisponivel() {
        return this.disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

};
