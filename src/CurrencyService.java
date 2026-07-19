import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 * Handles talking to the ExchangeRate-API and doing the conversion math.
 *
 * This class has no user interface code. Its only job is:
 *   "Given an amount and two currencies, return the converted amount."
 */
public class CurrencyService {

    /**
     * Converts an amount from one currency to another using live rates.
     *
     * The API gives every rate compared to USD, so:
     *   rate(from -> to) = rateOfTo / rateOfFrom
     *   converted        = amount * rate(from -> to)
     */
    public double convert(double amount, String from, String to) throws Exception {
        String apiKey = ConfigLoader.getApiKey();

        // Build the web address (URL) and download the response.
        String urlText = "https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/USD";
        URL url = new URL(urlText);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.connect();

        // The response is JSON text. Gson turns it into objects we can read.
        InputStream input = connection.getInputStream();
        JsonObject data = JsonParser.parseReader(new InputStreamReader(input)).getAsJsonObject();
        JsonObject rates = data.getAsJsonObject("conversion_rates");

        double rateOfFrom = rates.get(from).getAsDouble();
        double rateOfTo = rates.get(to).getAsDouble();

        return amount * (rateOfTo / rateOfFrom);
    }
}

