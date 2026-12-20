package lopez.noa.evenMad.mappers;

import lopez.noa.evenMad.dto.creation.CreateVenueDTO;
import lopez.noa.evenMad.dto.response.ResponseVenueDTO;
import lopez.noa.evenMad.documents.Venue;
import lopez.noa.evenMad.documents.subdocuments.Address;
import lopez.noa.evenMad.utils.SlugHelper;

public class VenueMapper {
    // Tranforms Venue into the Response DTO
    public static ResponseVenueDTO toResponseDTO(Venue venue) {
        return new ResponseVenueDTO(
                venue.getId(), venue.getName(), venue.getAlias(), venue.getSlug(), venue.getCapacity(),
                venue.getAffectedStreets(), venue.getLocation(), getAddressResponseDTO(venue.getAddress()));

    }

    // Creates Venue from DTO
    public static Venue fromCreateDtoToVenue(CreateVenueDTO dto) {
        Venue venue = new Venue();

        venue.setName(dto.name());
        venue.setAlias(dto.alias());
        venue.setSlug(SlugHelper.toSlug(dto.name()));
        venue.setCapacity(dto.capacity());
        venue.setLocation(dto.location());
        venue.setAddress(dto.address());
        venue.setAffectedStreets(dto.affectedAreas());

        return venue;
    }

    // Transforms an Address into its response DTO
    private static Address getAddressResponseDTO(Address address) {
        return address;
    }

}
