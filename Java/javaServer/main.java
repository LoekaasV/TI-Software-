package Java.javaServer;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.Headers;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;

import java.io.IOException;
import java.io.OutputStream;
import java.io.InputStream;



abstract class ServHandler implements HttpHandler{
    boolean checkMethod(HttpExchange httpExchange, String method) throws IOException {
        if (httpExchange.getRequestMethod().equals(method)) {
        return true;
        }
        httpExchange.sendResponseHeaders(405, -1); // Method not allowed
        return false;
    }
    void sendResponse(HttpExchange httpExchange, String response) throws IOException {
        // Adds a header to the message and specifies the content type to be a plain string of text
        Headers headers = httpExchange.getResponseHeaders();
        headers.add("Content-type", "text/plain");
        // Sends the http code "OK" and declares the response length
        httpExchange.sendResponseHeaders(200, response.length());
        //Writes the String as bytes through an OutputStream and closes it after use
        OutputStream os = httpExchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}

class GETHandler extends ServHandler{
    public void handle(HttpExchange exchange) throws IOException {
        if (checkMethod(exchange, "GET")) {
            sendResponse(exchange, "Hi, this is the GETHandler :-)");
        }
    }

}

class POSTHandler extends ServHandler{
    public void handle(HttpExchange exchange) throws IOException {
        
        if (checkMethod(exchange, "POST")) {
            InputStream is = exchange.getRequestBody(); // Declares an InputStream to read the body of the incoming request
            String payload = new String(is.readAllBytes()); // Reads all bytes coming in and turns them into a String
            is.close(); // Closes the InputStream
            System.out.println(payload);// Prints the bytes that came in from the request into the terminal (i think)
            sendResponse(exchange, "Data received, thank you very much :^)"); 
        }
    }

}

public class main {
    public static void main(String[] args){
        InetAddress localhost;
        try {
            localhost = InetAddress.getLocalHost();
        }
        catch (UnknownHostException e) {
            return;
        }
        System.out.println("Local address: " + localhost);
        try {
            // Create a new server on all network interfaces on port 8000
            HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", 8000), 0);
            server.createContext("/get_data", new GETHandler()); // Link access points to handlers
            server.createContext("/post_data", new POSTHandler());
            server.start(); // Start the server (duh)
        }
        catch (IOException e) {
            System.err.println("IOException: " + e.getMessage()); // Print an error message (If there even is one to begin with)
        }
    }    
}
