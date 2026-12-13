package lopez.noa.evenMad.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.io.JsonEOFException;
import io.swagger.v3.core.util.Json;
import lopez.noa.evenMad.clients.FootballDataClient;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@Service
public class FootballDataService {


    private final FootballDataClient apiClient;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public FootballDataService(FootballDataClient apiClient) {
        this.apiClient = apiClient;
    }

    // REMEMBER CAMBIAR EXCEPCIONES
    private void cleanFootballData(int teamID) throws IOException, InterruptedException {
        // Result of API request (the body of HttpResponse)
        String jsonApiMatches = apiClient.getTeamMatches(teamID);


        if (isValidRoot(jsonApiMatches)) return;

        // full Json from request
        JsonNode root = objectMapper.readTree(jsonApiMatches);

        JsonNode matches = objectMapper.readTree("matches");

        // checks if its an array and if is not empty
        if (!matches.isArray() || matches.isEmpty()) return;

        for (JsonNode match : matches) {

            // Teams
            JsonNode homeTeamNode = match.path("homeTeam");

            int homeTeamID = homeTeamNode.path("id").asInt();

            // if it's not homeTeam the one we are looking for we don't want it
            if (isHomeTeam(teamID, homeTeamID)) continue;

            String homeTeamName = homeTeamNode.path("name").asString();
            String awayTeam = match.path("awayTeam").path("name").asString();

            // name of competition
            String competition = match.path("competition").path("name").asString();

            // date of match in format UTC -> yyyy-MM-hh:mm:ss
            String utcDate = match.path("utcDate").asString();

            // TODO parse String date into LocalDateTime
            // TODO use service to save it
        }

    }

    // checks if root json is not empty or null
    private boolean isValidRoot(String rawJson) {
        return rawJson == null || rawJson.isBlank();
    }

    /**
     * Checks if the team selected is going to play home
     *
     * @param teamId      -> team that has to play home
     * @param teamToMatch -> team that is going to be checked
     */
    private boolean isHomeTeam(int teamId, int teamToMatch) {
        return teamId == teamToMatch;
    }

}
