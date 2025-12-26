package anton.kaliadau.pet.repository;

import anton.kaliadau.pet.model.Pet;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PetRepository extends ReactiveMongoRepository<Pet, ObjectId> {
}
