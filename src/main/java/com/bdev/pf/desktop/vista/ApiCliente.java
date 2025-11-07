
package com.bdev.pf.desktop.vista;

import com.bdev.pf.desktop.dto.Producto;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;



/**
 *
 * @author bdev
 */
public class ApiCliente {
    private static final String API_URL = "http://localhost:8080/api/productos";
    public static void enviarNuevoProducto(Producto producto) {
        try {
            // 1. Crear un convertidor de JSON (ObjectMapper)
            ObjectMapper objectMapper = new ObjectMapper();
            
            // 2. Convertir el objeto Producto a un String JSON
            String requestBody = objectMapper.writeValueAsString(producto);

            // 3. Crear el cliente HTTP
            HttpClient client = HttpClient.newHttpClient();

            // 4. Crear la petición (Request)
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL).create(API_URL)) // La URL del endpoint @PostMapping
                    .header("Content-Type", "application/json") // Informar que enviamos JSON
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody)) // El método y el cuerpo
                    .build();

            // 5. Enviar la petición y recibir la respuesta
            // Usamos .send() que es sincrónico (bloquea hasta tener respuesta)
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // 6. Imprimir el resultado
            System.out.println("Código de respuesta: " + response.statusCode());
            System.out.println("Cuerpo de la respuesta: " + response.body());

            if (response.statusCode() == 201) { // 201 = CREATED
                System.out.println("¡Producto creado exitosamente!");
                // Opcional: convertir la respuesta (que es JSON) de nuevo a un objeto Producto
                Producto productoCreado = objectMapper.readValue(response.body(), Producto.class);
                System.out.println("ID del nuevo producto: " + productoCreado.getNombre());
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error al enviar el producto: " + e.getMessage());
        }
    }

    /**
     *
     * @return
     */
    public List<Producto> obtenerProductos(int page, int size) {
        try {
            // Construimos la URL con parámetros
            String url = String.format("%s?page=%d&size=%d", API_URL, page, size);

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                ObjectMapper mapper = new ObjectMapper();
                return mapper.readValue(response.body(), new TypeReference<List<Producto>>() {});
            } else {
                System.err.println("Error HTTP: " + response.statusCode());
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
        return List.of();
    }
    
}
