package lopez.noa.evenMad.clients;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;

/**
 * Class for requests to the Football Data API (that's the name of the API)
 */

@Component
public class ApiFootballDataClient extends BaseHttpClient {

    private static final String BASE_URL = "https://api.football-data.org/v4";

    // Gets API Key from .env and injects it through @Value
    public ApiFootballDataClient(@Value("${FOOTBALL_DATA_API_KEY}") String apiToken) {
        super(BASE_URL, apiToken);
    }

    // TODO cambiar excepcion

    /**
     *
     * @param teamID the only variable in the URL that returns the matches from a team
     * @return String with the JSON content
     */
    public String getTeamMatches(int teamID) throws IOException, InterruptedException {
        return get(new String(String.format("%s/%d/matches?status=SCHEDULED", BASE_URL, teamID)),
                Map.of("X-Auth-Token", getApiToken()));
    }
}
