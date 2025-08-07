package com.aluracursos.literalura.catalogo.service;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaApi {

    private static final String BASE_URL = "https://gutendex.com/books/?search=";

    private final HttpClient client;

    public ConsultaApi() {
        this.client = HttpClient.newHttpClient();
    }

    /**
     * Consulta la API de Gutendex por el título del libro.
     *
     * @param titulo Título del libro a buscar
     * @return Cuerpo de respuesta JSON como String
     */
    public String buscarLibroPorTitulo(String titulo) {
        String url = BASE_URL + titulo.replace(" ", "+"); // encodeo simple

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return response.body();
            } else {
                System.err.println("⚠️ Error al consultar la API. Código: " + response.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            System.err.println("❌ Error al conectar con la API: " + e.getMessage());
        }

        return "";
    }
}

