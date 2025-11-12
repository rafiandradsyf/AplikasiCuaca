package appcuaca;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class WeatherService {

    // GANTI dengan API key kamu
    private static final String API_KEY = "23f4bbbd09ed801ebc23498ef2b7a19f";

    // Ambil JSON dari API
    private static String getJson(String kota) throws Exception {
        String kotaEncoded = kota.trim().replace(" ", "%20");
        String urlString = "https://api.openweathermap.org/data/2.5/weather"
                + "?q=" + kotaEncoded
                + "&appid=" + API_KEY
                + "&units=metric"
                + "&lang=id";

        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        int responseCode = conn.getResponseCode();
        if (responseCode != HttpURLConnection.HTTP_OK) {
            throw new Exception("Gagal mengambil data. Kode: " + responseCode);
        }

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream())
        );
        StringBuilder response = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            response.append(line);
        }

        reader.close();
        conn.disconnect();

        return response.toString();
    }

    // Pars JSON: ambil name, main.temp, weather[0].description
    private static WeatherInfo parseWeather(String json) throws Exception {
        String kota = extractString(json, "\"name\":\"", "\"");
        String tempStr = extractNumberAfter(json, "\"temp\":");
        double suhu = Double.parseDouble(tempStr);
        String deskripsi = extractString(json, "\"description\":\"", "\"");

        return new WeatherInfo(kota, suhu, deskripsi);
    }

    // Fungsi publik yang nanti dipanggil dari FormCuaca
    public static WeatherInfo getWeather(String kota) throws Exception {
        String json = getJson(kota);
        return parseWeather(json);
    }

    // Helper: ambil string di antara prefix dan tanda akhir
    private static String extractString(String json, String prefix, String endChar) throws Exception {
        int startIndex = json.indexOf(prefix);
        if (startIndex == -1) {
            throw new Exception("Gagal menemukan " + prefix);
        }
        startIndex += prefix.length();
        int endIndex = json.indexOf(endChar, startIndex);
        if (endIndex == -1) {
            throw new Exception("Gagal menemukan akhir string untuk " + prefix);
        }
        return json.substring(startIndex, endIndex);
    }

    // Helper: ambil angka setelah label (sampai karakter bukan angka/titik/minus)
    private static String extractNumberAfter(String json, String label) throws Exception {
        int startIndex = json.indexOf(label);
        if (startIndex == -1) {
            throw new Exception("Gagal menemukan " + label);
        }
        startIndex += label.length();
        int endIndex = startIndex;

        while (endIndex < json.length()
                && "0123456789.-".indexOf(json.charAt(endIndex)) != -1) {
            endIndex++;
        }

        return json.substring(startIndex, endIndex);
    }
}
