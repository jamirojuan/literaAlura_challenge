package com.alura.literaAlura_challenge.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumoAPI {
    public String obtenerDatos(String url){
        //HttpClient client = HttpClient.newHttpClient();
        HttpClient client = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.ALWAYS)
                .build();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();
        HttpResponse<String> response = null;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
            int statusCode = response.statusCode(); // Obtener el código de estado
            String json = response.body();

            System.out.println("Código de estado: " + statusCode);
            System.out.println("JSON de consumoAPI: " + json);

            if (statusCode == 200 && !json.isEmpty()) { // Verificar código de estado y si el JSON no está vacío
                return json;
            } else {
                System.out.println("La API devolvió una respuesta vacía o un error.");
                return null; // Devolver null o una cadena vacía para indicar que no se encontraron datos
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
