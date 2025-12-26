package anton.kaliadau.pet.service;

import anton.kaliadau.pet.model.Pet;
import org.bson.types.ObjectId;
import reactor.core.publisher.Mono;

public interface PetService {
    Mono<Pet> save(Pet pet);

    Mono<Pet> getById(ObjectId id);
}
