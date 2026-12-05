
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.OutputStream;

public class App {
    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(
            new InetSocketAddress("0.0.0.0", 8081), 0);

        server.createContext("/", exchange -> {
            String response = """
                Hello DevOps CI/CD Pipeline!
                Welcome to Jenkins Automation!
                Application running on port 8081.
                """;

            exchange.sendResponseHeaders(200, response.length());

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        });

        server.start();

        System.out.println("Application started on port 8081");
    }
}

