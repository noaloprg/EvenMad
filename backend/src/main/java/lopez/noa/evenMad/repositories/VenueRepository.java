package lopez.noa.evenMad.repositories;

import lopez.noa.evenMad.documents.Venue;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VenueRepository extends MongoRepository<Venue, String> {
    Venue findByNameIgnoreCase(String name);
    Venue findByAliasIgnoreCase(String alias);
    boolean existsByName(String name);
}
