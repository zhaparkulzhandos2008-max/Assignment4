import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class HttpServerApp {

    public static void main(String[] args) throws Exception {

        HttpServer server =
                HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/students", new StudentHandler());

        server.start();
        System.out.println(
                "REST API: http://localhost:8080/students");
    }
}
