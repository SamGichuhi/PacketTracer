import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpsServer;

import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer .create(new InetSocketAddress(8080), 0);
        server .createContext("/", exchange -> {
            String file = exchange.getRequestURI().getPath();
            if (file.equals("/")) {
                file ="/index.html";
            }
            
            if(!file.equals("/index.html")&&
                !file.equals("/style.css")&&
                !file.equals("/script.js")) {
                exchange.sendResponseHeaders(404, 0);
                exchange.getResponseBody().close();
                return;
            }


            byte[] response = Files.readAllBytes(
                Path.of("." + file)
            );
            String type = file.endsWith(".css")
            ? "text/css"
            : "text/html";

            exchange.getResponseHeaders().set(
                "Content-Type", type + "; charset=UTF-8"
            );

            exchange.sendResponseHeaders(200, response.length);
            exchange.getResponseBody().write(response);
            exchange.close();
        });
         server.start();
        System.out.println("Website running!");
    }
} 