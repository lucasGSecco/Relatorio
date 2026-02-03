package model;

import java.time.LocalDate;

public class Relatorio {

    private User autor;
    private LocalDate data;
    private String texto;

    public Relatorio(User autor, LocalDate data, String texto) {
        this.autor = autor;
        this.data = data;
        this.texto = texto;
    }

    public User getAutor() {
        return autor;
    }

    public LocalDate getData() {
        return data;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }
}
