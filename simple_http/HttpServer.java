package simple_http;
import java.io.*;
import java.net.*;

public class HttpServer {
    private int port;

    public HttpServer(int port) {
        this.port = port;
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("HTTP server started on port " + port);

            while (true) {
                try (Socket clientSocket = serverSocket.accept()) {
                    handleConnection(clientSocket);
                } catch (IOException e) {
                    System.err.println("Error handling connection: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleConnection(Socket clientSocket) throws IOException {
        BufferedReader input = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream())
        );

        String line;
        StringBuilder request = new StringBuilder();

        while (!(line = input.readLine()).isBlank()) {
            request.append(line).append("\n");
        }

        System.out.println("Request received:\n" + request);

        String body = "<html><body><h1>Hello from the Java HTTP Server!</h1></body></html>";

        String response =
                "HTTP/1.1 200 OK\r\n" +
                "Content-Type: text/html; charset=UTF-8\r\n" +
                "Content-Length: " + body.getBytes().length + "\r\n" +
                "\r\n" +
                body;

        OutputStream output = clientSocket.getOutputStream();
        output.write(response.getBytes());
        output.flush();
    }
}
