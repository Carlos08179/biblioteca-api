package src.handlers;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import src.dao.AutorDAO;
import src.models.Autor;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class AutorHandler implements HttpHandler {
    private final AutorDAO dao = new AutorDAO();

    @Override
    public void handle(HttpExchange ex) throws IOException {
        String method = ex.getRequestMethod();
        String path = ex.getRequestURI().getPath();
        String[] parts = path.split("/");

        try {
            if (method.equals("GET") && parts.length == 2) {
                // GET /autores
                List<Autor> lista = dao.getAll();
                String json = "[" + lista.stream().map(Autor::toJson).collect(Collectors.joining(",")) + "]";
                sendResponse(ex, 200, json);

            } else if (method.equals("GET") && parts.length == 3) {
                // GET /autores/{id}
                int id = Integer.parseInt(parts[2]);
                Autor a = dao.getById(id);
                if (a != null) sendResponse(ex, 200, a.toJson());
                else sendResponse(ex, 404, "{\"error\":\"No encontrado\"}");

            } else if (method.equals("POST")) {
                // POST /autores
                String body = new BufferedReader(new InputStreamReader(ex.getRequestBody()))
                        .lines().collect(Collectors.joining());
                Autor a = parseAutor(body);
                dao.insert(a);
                sendResponse(ex, 201, "{\"mensaje\":\"Autor creado\"}");

            } else if (method.equals("PUT") && parts.length == 3) {
                // PUT /autores/{id}
                int id = Integer.parseInt(parts[2]);
                String body = new BufferedReader(new InputStreamReader(ex.getRequestBody()))
                        .lines().collect(Collectors.joining());
                Autor a = parseAutor(body);
                a.setId(id);
                dao.update(a);
                sendResponse(ex, 200, "{\"mensaje\":\"Autor actualizado\"}");

            } else if (method.equals("DELETE") && parts.length == 3) {
                // DELETE /autores/{id}
                int id = Integer.parseInt(parts[2]);
                dao.delete(id);
                sendResponse(ex, 200, "{\"mensaje\":\"Autor eliminado\"}");

            } else {
                sendResponse(ex, 405, "{\"error\":\"Metodo no permitido\"}");
            }
        } catch (SQLException e) {
            sendResponse(ex, 500, "{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    private Autor parseAutor(String json) {
        String nombre = extractValue(json, "nombre");
        String nacionalidad = extractValue(json, "nacionalidad");
        return new Autor(0, nombre, nacionalidad);
    }

    private String extractValue(String json, String key) {
        String search = "\"" + key + "\":\"";
        int start = json.indexOf(search) + search.length();
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }

    private void sendResponse(HttpExchange ex, int code, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json");
        ex.sendResponseHeaders(code, bytes.length);
        ex.getResponseBody().write(bytes);
        ex.getResponseBody().close();
    }
}