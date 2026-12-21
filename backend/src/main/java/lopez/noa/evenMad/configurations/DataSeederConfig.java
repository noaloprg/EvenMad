package lopez.noa.evenMad.configurations;

import lopez.noa.evenMad.dto.creation.CreateEventDTO;
import lopez.noa.evenMad.dto.creation.CreateVenueDTO;
import lopez.noa.evenMad.constants.AppConstants;
import lopez.noa.evenMad.documents.Venue;
import lopez.noa.evenMad.documents.subdocuments.Address;
import lopez.noa.evenMad.documents.subdocuments.ConcertDetails;
import lopez.noa.evenMad.documents.subdocuments.MatchDetails;
import lopez.noa.evenMad.repositories.EventRepository;
import lopez.noa.evenMad.repositories.VenueRepository;
import lopez.noa.evenMad.services.EventService;
import lopez.noa.evenMad.services.VenueService;
import lopez.noa.evenMad.utils.VenueCatalog;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;

import java.time.Instant;
import java.util.List;

/**
 * Class that seeds the DB with the app venues
 */
@Configuration
public class DataSeederConfig {

    @Bean
    public CommandLineRunner dataSeeder(
            EventService eventService, VenueService venueService,
            EventRepository eventRepository, VenueRepository venueRepository) {
        return args -> {

            // REMEMBER comment this lines
            // deletes all ONLY DURING develop stage
            eventRepository.deleteAll();
            venueRepository.deleteAll();

            List<String> idVenues = createVenues(venueService);
            createEvents(eventService, idVenues);

        };
    }

    // EVENTS SEEDER CREATION
    private static void createEvents(EventService serivce, List<String> idVenues) {
        // BERNABEU EVENTS

        // concerts
        serivce.createNewEvent(
                new CreateEventDTO(
                        Instant.parse("2024-05-29T20:10:00Z"),        // ya en UTC
                        Instant.parse("2024-05-29T23:45:00Z"),        // ya en UTC
                        "imagenUrl",
                        idVenues.get(0),
                        new ConcertDetails(
                                "Taylor Swift",
                                "The eras tour"
                        )

                )
        );

        serivce.createNewEvent(
                new CreateEventDTO(
                        Instant.parse("2024-07-21T21:30:00Z"),        // ya en UTC
                        Instant.parse("2024-07-22T00:15:00Z"),
                        "imagenUrl",
                        idVenues.get(0),
                        new ConcertDetails(
                                "Karol G",
                                "Mañana será bonito tour"
                        )
                )
        );

        // matches
        serivce.createNewEvent(
                new CreateEventDTO(
                        Instant.parse("2024-09-17T21:00:00Z"),        // ya en UTC
                        Instant.parse("2024-09-17T22:55:00Z"),
                        "imagenUrl",
                        idVenues.get(0),
                        new MatchDetails(
                                "UEFA Champions League",
                                "Real Madrid",
                                "FC Barcelona"
                        )
                )
        );


        serivce.createNewEvent(
                new CreateEventDTO(
                        Instant.parse("2024-10-26T21:30:00Z"),        // ya en UTC
                        Instant.parse("2024-10-26T23:15:00Z"),
                        "imagenUrl",
                        idVenues.get(0),
                        new MatchDetails(
                                "UEFA Champions League",
                                "Real Madrid",
                                "VfB Stuttgart"
                        )
                )
        );

        // Metropolitano events
        // BERNABEU EVENTS

        // concerts
        serivce.createNewEvent(
                new CreateEventDTO(
                        Instant.parse("2025-06-21T21:10:00Z"),        // ya en UTC
                        Instant.parse("2025-06-21T23:45:00Z"),
                        "imagenUrl",
                        idVenues.get(1),
                        new ConcertDetails(
                                "DELLAFUENTE",
                                "Metropolitano 2025"
                        )

                )
        );

        // matches
        serivce.createNewEvent(
                new CreateEventDTO(
                        Instant.parse("2026-09-29T21:00:00Z"),        // ya en UTC
                        Instant.parse("2026-09-29T22:55:00Z"),
                        "imagenUrl",
                        idVenues.get(1),
                        new MatchDetails(
                                "La Liga",
                                "Atletico de Madrid",
                                "FC Barcelona"
                        )
                )
        );
    }

    // VENUES SEEDER CREATION

    /**
     * Creates the seeder venues
     *
     * @param service
     * @return list of ID venues to referenciate later the events with the venue
     */
    private static List<String> createVenues(VenueService service) throws Exception {
        Venue venue1 = service.createNewVenue(
                new CreateVenueDTO(
                        VenueCatalog.BERNABEU.getFullName(),
                        VenueCatalog.BERNABEU.getAlias(),
                        83186,
                        List.of("Avenida de Concha Espina", "Paseo de la Castellana",
                                "Calle de Rafael Salgado", "Calle del Profesor Waksman", "Calle del Padre Damián"),
                        new GeoJsonPoint(-3.68835, 40.45306),
                        new Address("Paseo de la Castellana", "Madrid", 28046, 138)
                )
        );

        Venue venue2 = service.createNewVenue(
                new CreateVenueDTO(
                        VenueCatalog.METROPOLITANO.getFullName(),
                        VenueCatalog.METROPOLITANO.getAlias(),
                        70813,
                        List.of("Avenida de Arcentales", "Avenida de Luis Aragonés",
                                "Avenida de Canillejas a Vicálvaro", "Calle de Estocolmo", "M-40"),
                        new GeoJsonPoint(-3.59944, 40.43611),
                        new Address("Avenida de Arcentales", "Madrid", 28022, 37)
                )
        );
        return List.of(venue1.getId(), venue2.getId());
    }
}
