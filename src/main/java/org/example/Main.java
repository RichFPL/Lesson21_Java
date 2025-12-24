package org.example;


import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/calc", new CalcHandler());

        server.start();
    }

    static class CalcHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String query = exchange.getRequestURI().getQuery();

            int n1 = 0, n2 = 0;
            String type = "";

            String[] pairs = query.split("&");
            for (String pair : pairs) {
                String[] kv = pair.split("=");
                if (kv[0].equals("num1")) n1 = Integer.parseInt(kv[1]);
                if (kv[0].equals("num2")) n2 = Integer.parseInt(kv[1]);
                if (kv[0].equals("type")) type = kv[1];
            }

            int result = 0;
            if (type.equals("sum")) result = n1 + n2;
            else if (type.equals("sub")) result = n1 - n2;
            else if (type.equals("mul")) result = n1 * n2;
            else if (type.equals("div")) result = n1 / n2;

            String response = "Result = " + result;

            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }
}

