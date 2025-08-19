package org.example;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ApiService {

    private final String apiKey;

    public ApiService(String apiKey) {
        this.apiKey = apiKey;
    }

    public double obtenerTasa(String monedaBase, String monedaDestino) {
        try {
            String urlStr = "https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/" + monedaBase;
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder content = new StringBuilder();
            String line;

            while ((line = in.readLine()) != null) {
                content.append(line);
            }
            in.close();
            conn.disconnect();

            // Parsear JSON
            JsonObject jsonObject = JsonParser.parseString(content.toString()).getAsJsonObject();
            double tasa = jsonObject.getAsJsonObject("conversion_rates").get(monedaDestino).getAsDouble();
            return tasa;

        } catch (Exception e) {
            System.out.println("Error al obtener la tasa: " + e.getMessage());
            return 0;
        }
    }
}
