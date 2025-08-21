import java.io.*;
import java.net.*;
import java.nio.file.Files;
import java.util.*;

public class ChatServer {
    private int port;
    private List<String> messages = Collections.synchronizedList(new ArrayList<>());

    public ChatServer(int port) {
        this.port = port;
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Chat Server started on port " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                new Thread(() -> handleConnection(clientSocket)).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleConnection(Socket clientSocket) {
        try (BufferedReader input = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                OutputStream output = clientSocket.getOutputStream()) {

            System.out.println("New connection from " + clientSocket.getInetAddress() + ":" + clientSocket.getPort());

            String line;
            List<String> requestLines = new ArrayList<>();
            while (!(line = input.readLine()).isBlank()) {
                requestLines.add(line);
            }

            System.out.println("=== REQUEST RECEIVED ===");
            for (String l : requestLines) {
                System.out.println(l);
            }

            String firstLine = requestLines.get(0);
            String method = firstLine.split(" ")[0];
            String path = firstLine.split(" ")[1];

            System.out.println("Method: " + method);
            System.out.println("Path: " + path);

            String body = "";
            if ("POST".equalsIgnoreCase(method)) {
                int contentLength = 0;
                for (String header : requestLines) {
                    if (header.toLowerCase().startsWith("content-length:")) {
                        contentLength = Integer.parseInt(header.split(":")[1].trim());
                    }
                }

                System.out.println("Content-Length: " + contentLength);

                char[] bodyChars = new char[contentLength];
                input.read(bodyChars, 0, contentLength);
                body = new String(bodyChars);

                System.out.println("Request body: " + body);
                messages.add(body);
            }

            String responseBody = "";
            if ("GET".equalsIgnoreCase(method) && "/".equals(path)) {
                File file = new File("index.html");
                if (file.exists()) {
                    byte[] content = Files.readAllBytes(file.toPath());
                    String header = "HTTP/1.1 200 OK\r\n" +
                            "Content-Type: text/html; charset=UTF-8\r\n" +
                            "Content-Length: " + content.length + "\r\n" +
                            "\r\n";
                    output.write(header.getBytes());
                    output.write(content);
                    output.flush();
                    System.out.println("Served index.html");
                    clientSocket.close();
                    return; // exit method to avoid executing the rest
                } else {
                    responseBody = "index.html not found";
                }
            }

            if ("GET".equalsIgnoreCase(method) && "/messages".equals(path)) {
                synchronized (messages) {
                    responseBody = String.join("\n", messages);
                }
            }

            System.out.println("Responding with: " + responseBody);

            String response = "HTTP/1.1 200 OK\r\n" +
                    "Content-Type: text/plain; charset=UTF-8\r\n" +
                    "Content-Length: " + responseBody.getBytes().length + "\r\n" +
                    "\r\n" +
                    responseBody;

            output.write(response.getBytes());
            output.flush();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
