package lopez.noa.evenMad.dto.creation;

import lopez.noa.evenMad.documents.subdocuments.Details;

import java.time.Instant;


public record CreateEventDTO(
        Instant startTime,
        Instant endTime,
        String imageUrl,
        String venueID,
        Details details
) {
}
