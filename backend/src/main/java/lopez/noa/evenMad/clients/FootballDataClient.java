package lopez.noa.evenMad.clients;

import org.springframework.beans.factory.annotation.Value;

public class FootballDataClient extends BaseHttpClient {

    private static final String BASE_URL = "https://api.football-data.org/v4";

    // Gets API Key from .env and injects it through @Value
    public FootballDataClient(@Value("${FOOTBALL_DATA_API_KEY}") String apiToken) {
        super(BASE_URL, apiToken);
    }

    public void
}
