package model;

public class Aluno {

    private String nome;
    private String data_nasc;
    private String turma;
    private String numero;

    //CONSTRUTOR
    public Aluno (String nome, String data_nasc) {

        this.nome = nome;
        this.data_nasc = data_nasc;
    }

    //Contrutor vazio
    public Aluno() {

    }

    //Getters e Setters

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getData_nasc() {
        return this.data_nasc;
    }

    public void setData_nasc(String dataNasc) {
        this.data_nasc = dataNasc;
    }

    public String getTurma() {
        return this.turma;
    }

    public void setTurma(String turma) {
        this.turma = turma;
    }

    public String getNumero() {
        return this.numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

};
