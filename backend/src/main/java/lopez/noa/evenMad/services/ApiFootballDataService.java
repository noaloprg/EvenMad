package lopez.noa.evenMad.services;

import lopez.noa.evenMad.clients.ApiFootballDataClient;
import lopez.noa.evenMad.documents.Venue;
import lopez.noa.evenMad.documents.subdocuments.MatchDetails;
import lopez.noa.evenMad.dto.creation.CreateEventDTO;
import lopez.noa.evenMad.utils.DataHelper;
import lopez.noa.evenMad.utils.VenueCatalog;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;

@Service
public class ApiFootballDataService {


    private final ApiFootballDataClient apiClient;
    private final EventService eventService;
    private final VenueService venueService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    //Map that contains the teamID and the alias of the venue / stadium
    private final Map<Integer, String> TEAM_TO_VENUE_ALIAS = Map.of(
            86, VenueCatalog.METROPOLITANO.getAlias()
    );

    public ApiFootballDataService(ApiFootballDataClient apiClient, EventService eventService, VenueService venueService) {
        this.apiClient = apiClient;
        this.eventService = eventService;
        this.venueService = venueService;
    }

    public void syncMatches() {
        // ingestTeamMatches(78, );
    }

    // REMEMBER CAMBIAR EXCEPCIONES
    private void ingestTeamMatches(int teamID) throws IOException, InterruptedException {
        // Result of API request (the body of HttpResponse)
        String jsonApiMatches = apiClient.getTeamMatches(teamID);

        // venueId
        String venueID = getVenueIdFromTeamId(teamID);

        //Request json cleaning
        cleanRequestJsonMatches(teamID, venueID, jsonApiMatches);
    }

    /**
     *
     * @param teamID         team id indicated in superior method
     * @param venueId        venue id that comes from venueService depending on the name
     * @param jsonApiMatches root json string
     */
    private void cleanRequestJsonMatches(int teamID, String venueId, String jsonApiMatches) {

        if (!isValidRoot(jsonApiMatches)) return;

        // full Json from request
        JsonNode root = objectMapper.readTree(jsonApiMatches);

        JsonNode matches = root.path("matches");

        // checks if its an array and if is not empty
        if (!matches.isArray() || matches.isEmpty()) return;

        for (JsonNode match : matches) {
            // TEAMS
            JsonNode homeTeamNode = match.path("homeTeam");

            int homeTeamID = homeTeamNode.path("id").asInt();

            // if it's not homeTeam the one we are looking for we don't want it
            if (!isHomeTeam(teamID, homeTeamID)) continue;

            String homeTeamName = homeTeamNode.path("name").asString();
            String awayTeam = match.path("awayTeam").path("name").asString();

            // name of competition
            String competition = match.path("competition").path("name").asString();

            // date of match in format UTC -> yyyy-MM-hh:mm:ss
            String inputDate = match.path("utcDate").asString();


            // if there is anything null or blank skips to the next match
            if (!checkRequiredFields(List.of(homeTeamName, awayTeam, competition, inputDate))) continue;


            Instant utcDate = DataHelper.fromStringToSpainInstant(inputDate);
            // it the date is from a past day we don't want it
            if (utcDate.isBefore(Instant.now())) continue;

            // creates the event and saves it in the DB
            eventService.createNewEvent(new CreateEventDTO(
                    utcDate,
                    utcDate.plus(90, ChronoUnit.MINUTES),
                    // TODO ver que hago con fotos
                    null,
                    venueId,
                    new MatchDetails(
                            competition,
                            homeTeamName,
                            awayTeam
                    )
            ));
        }
    }

    /**
     * Checks if fields that hacve to be not null are filled
     *
     * @param fields
     * @return
     */
    private boolean checkRequiredFields(List<String> fields) {
        return fields.stream().noneMatch(f -> f.isBlank());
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

    /**
     * Gets venueID from the teamID that referenciates the alias
     *
     * @param teamId
     * @return id of venue
     */
    private String getVenueIdFromTeamId(int teamId) {
        String alias = TEAM_TO_VENUE_ALIAS.get(teamId);

        // TODO mirar tem de Optionals y de nulls
        if (alias == null) return null;

        Venue venue = venueService.getByAlias(alias);

        return venue != null ? venue.getId() : null;
    }
}
