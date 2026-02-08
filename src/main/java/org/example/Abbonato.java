package org.example;

public class Abbonato {
    private int id;
    private String nome;
    private String cognome;
    private int anno_nascita;

    public Abbonato (int id, String nome, String cognome, int anno_nascita) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.anno_nascita = anno_nascita;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public int getAnno_nascita() {
        return anno_nascita;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Cognome: " + cognome + " | Anno nascita: " + anno_nascita;
    }
}