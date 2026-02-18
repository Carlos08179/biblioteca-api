import com.sun.net.httpserver.HttpServer;
import src.handlers.AutorHandler;
import src.handlers.LibroHandler;

import java.io.IOException;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/autores", new AutorHandler());
        server.createContext("/libros", new LibroHandler());
        server.start();
        System.out.println("Servidor corriendo en http://localhost:8080");
    }
}