package simple_http;
public class Main {
    public static void main(String[] args) {
        HttpServer servidor = new HttpServer(8080);
        servidor.start();
    }
}