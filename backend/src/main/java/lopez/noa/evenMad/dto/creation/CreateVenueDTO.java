package lopez.noa.evenMad.dto.creation;

import lopez.noa.evenMad.documents.subdocuments.Address;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;

import java.util.List;

public record CreateVenueDTO(
        String name,
        String alias,
        int capacity,
        List<String> affectedAreas,
        GeoJsonPoint location,
        Address address
) {
}
