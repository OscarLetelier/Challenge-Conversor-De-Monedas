import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CurrencyService {


    private static final String API_KEY = "fc95bc5e57d39dec34c3a16a";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";


    public CurrencyResponse convertCurrency(String from, String to, double amount) {

        String url = BASE_URL + API_KEY + "/pair/" + from + "/" + to + "/" + amount;



        // Cliente HTTP y Solicitud
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return new Gson().fromJson(response.body(), CurrencyResponse.class);

        } catch (Exception e) {
            throw new RuntimeException("Error al conectar con la API: " + e.getMessage());
        }
    }
}