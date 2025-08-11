import java.net.http.*;
import java.net.URI;

public class ApiService {
    private static final String API_KEY = "6ac0bd8f19c7987edbfdfab4";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";

    public static String getRatesJson(String baseCurrency) throws Exception {
        String url = BASE_URL + baseCurrency;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + baseCurrency))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("Erro ao chamar API: " + response.statusCode());
        }
        return response.body();
    }
}
