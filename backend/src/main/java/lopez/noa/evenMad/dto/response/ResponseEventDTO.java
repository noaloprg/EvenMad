package lopez.noa.evenMad.dto.response;

import lopez.noa.evenMad.documents.subdocuments.Details;

import java.time.Instant;

public record  ResponseEventDTO (
        String id,
        String title,
        String slug,
        Instant startTime,
        Instant endTime,
        String imageUrl,
        String venueId,
        Details details
){
}
