import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.OutputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentHandler implements HttpHandler {

    @Override
    public void handle(HttpExchange exchange) {
        try {
            Connection c = DB.connect();

            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            List<String> json = new ArrayList<>();

            while (rs.next()) {
                json.add(String.format(
                        "{\"id\":%d,\"name\":\"%s\"}",
                        rs.getInt("id"),
                        rs.getString("name")
                ));
            }

            String response = "[" + String.join(",", json) + "]";

            exchange.getResponseHeaders()
                    .add("Content-Type", "application/json");

            exchange.sendResponseHeaders(200, response.length());

            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

