import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class CurrencyConverter {

    public static double getRateFromJson(String json, String targetCurrency) {
        JsonObject root = JsonParser.parseString(json).getAsJsonObject();
        JsonObject ratesObj = null;

        if (root.has("rates")) {
            ratesObj = root.getAsJsonObject("rates");
        } else if (root.has("conversion_rates")) {
            ratesObj = root.getAsJsonObject("conversion_rates");
        } else {
            throw new RuntimeException("Formato JSON inesperado: sem 'rates' nem 'conversion_rates'");
        }

        if (!ratesObj.has(targetCurrency)) {
            throw new RuntimeException("Moeda não encontrada nas taxas: " + targetCurrency);
        }

        return ratesObj.get(targetCurrency).getAsDouble();
    }

    public static double convert(double amount, double rate) {
        return amount * rate;
    }
}

