package lopez.noa.evenMad.dto.response;

import lopez.noa.evenMad.documents.subdocuments.Address;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;

import java.util.List;

public record ResponseVenueDTO(
        String id,
        String name,
        String alias,
        String slug,
        int capacity,
        List<String> affectedStreets,
        GeoJsonPoint location,
        Address address
) {
}
