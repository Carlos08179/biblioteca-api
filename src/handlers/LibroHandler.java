package src.handlers;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import src.dao.LibroDAO;
import src.models.Libro;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class LibroHandler implements HttpHandler {
    private final LibroDAO dao = new LibroDAO();

    @Override
    public void handle(HttpExchange ex) throws IOException {
        String method = ex.getRequestMethod();
        String path = ex.getRequestURI().getPath();
        String[] parts = path.split("/");

        try {
            if (method.equals("GET") && parts.length == 2) {
                List<Libro> lista = dao.getAll();
                String json = "[" + lista.stream().map(Libro::toJson).collect(Collectors.joining(",")) + "]";
                sendResponse(ex, 200, json);

            } else if (method.equals("GET") && parts.length == 3) {
                int id = Integer.parseInt(parts[2]);
                Libro l = dao.getById(id);
                if (l != null) sendResponse(ex, 200, l.toJson());
                else sendResponse(ex, 404, "{\"error\":\"No encontrado\"}");

            } else if (method.equals("POST")) {
                String body = new BufferedReader(new InputStreamReader(ex.getRequestBody()))
                        .lines().collect(Collectors.joining());
                Libro l = parseLibro(body);
                dao.insert(l);
                sendResponse(ex, 201, "{\"mensaje\":\"Libro creado\"}");

            } else if (method.equals("PUT") && parts.length == 3) {
                int id = Integer.parseInt(parts[2]);
                String body = new BufferedReader(new InputStreamReader(ex.getRequestBody()))
                        .lines().collect(Collectors.joining());
                Libro l = parseLibro(body);
                l.setId(id);
                dao.update(l);
                sendResponse(ex, 200, "{\"mensaje\":\"Libro actualizado\"}");

            } else if (method.equals("DELETE") && parts.length == 3) {
                int id = Integer.parseInt(parts[2]);
                dao.delete(id);
                sendResponse(ex, 200, "{\"mensaje\":\"Libro eliminado\"}");

            } else {
                sendResponse(ex, 405, "{\"error\":\"Metodo no permitido\"}");
            }
        } catch (SQLException e) {
            sendResponse(ex, 500, "{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    private Libro parseLibro(String json) {
        String titulo = extractValue(json, "titulo");
        int anio = Integer.parseInt(extractValue(json, "anio"));
        int autorId = Integer.parseInt(extractValue(json, "autorId"));
        return new Libro(0, titulo, anio, autorId);
    }

    private String extractValue(String json, String key) {
        // Maneja tanto strings como números
        String searchStr = "\"" + key + "\":\"";
        String searchNum = "\"" + key + "\":";
        if (json.contains(searchStr)) {
            int start = json.indexOf(searchStr) + searchStr.length();
            int end = json.indexOf("\"", start);
            return json.substring(start, end);
        } else {
            int start = json.indexOf(searchNum) + searchNum.length();
            int end = json.indexOf(",", start);
            if (end == -1) end = json.indexOf("}", start);
            return json.substring(start, end).trim();
        }
    }

    private void sendResponse(HttpExchange ex, int code, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json");
        ex.sendResponseHeaders(code, bytes.length);
        ex.getResponseBody().write(bytes);
        ex.getResponseBody().close();
    }
}