import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

public class WeatherAPIClient {

    public static void main(String[] args) {
        String city = "London"; // You can make this dynamic
        String apiKey = "your_api_key"; // Replace with your actual API key
        String endpoint = String.format(
                "https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric",
                city, apiKey
        );

        try {
            URL url = new URL(endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(conn.getInputStream()));
                String inputLine;
                StringBuilder content = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    content.append(inputLine);
                }

                in.close();
                conn.disconnect();

                // Parse JSON response
                JSONObject json = new JSONObject(content.toString());
                JSONObject main = json.getJSONObject("main");
                JSONObject wind = json.getJSONObject("wind");
                JSONObject weather = json.getJSONArray("weather").getJSONObject(0);

                System.out.println("\n=== Weather Data ===");
                System.out.println("City: " + json.getString("name"));
                System.out.println("Temperature: " + main.getDouble("temp") + " °C");
                System.out.println("Humidity: " + main.getInt("humidity") + " %");
                System.out.println("Weather: " + weather.getString("description"));
                System.out.println("Wind Speed: " + wind.getDouble("speed") + " m/s");

            } else {
                System.out.println("Error: " + responseCode);
            }

        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
