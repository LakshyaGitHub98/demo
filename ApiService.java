import java.io.*;
import java.net.*;

public class ApiService {

    public static String sendUserData(String email,String name) {
        try {
            URL url = new URL("http://localhost:8080/test");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String jsonInput = String.format("{\"name\":\"%s\", \"email\":\"%s\"}", name, email);
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInput.getBytes("utf-8");
                os.write(input, 0, input.length);
            }
            // Read response
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line.trim());
            }
            conn.disconnect();
            return "Server Response: " + response.toString();
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public static String getUsersData() {
        try {
            URL url = new URL("http://localhost:8080/test");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line.trim());
            }
            conn.disconnect();
            return response.toString();
        } catch (Exception e) {
            return "[]"; // return empty array on error
        }
    }

    private static String readResponse(HttpURLConnection conn) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            response.append(line.trim());
        }
        conn.disconnect();
        return response.toString();
    }
}