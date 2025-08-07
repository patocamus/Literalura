package com.aluracursos.literalura.catalogo.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LibroDto {

    private String title;

    @JsonProperty("languages")
    private List<String> idiomas;

    @JsonProperty("download_count")
    private int numeroDeDescargas;

    private List<AutorDto> authors;

    // Getters y setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(List<String> idiomas) {
        this.idiomas = idiomas;
    }

    public int getNumeroDeDescargas() {
        return numeroDeDescargas;
    }

    public void setNumeroDeDescargas(int numeroDeDescargas) {
        this.numeroDeDescargas = numeroDeDescargas;
    }

    public List<AutorDto> getAuthors() {
        return authors;
    }

    public void setAuthors(List<AutorDto> authors) {
        this.authors = authors;
    }

    @Override
    public String toString() {
        return "📘 Título: " + title + "\n" +
                "👨‍💼 Autor: " + (authors.isEmpty() ? "Desconocido" : authors.get(0)) + "\n" +
                "🌐 Idioma: " + (idiomas.isEmpty() ? "N/D" : idiomas.get(0)) + "\n" +
                "⬇️ Descargas: " + numeroDeDescargas + "\n";
    }
}
