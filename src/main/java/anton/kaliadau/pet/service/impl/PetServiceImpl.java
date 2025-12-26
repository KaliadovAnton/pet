package anton.kaliadau.pet.service.impl;

import anton.kaliadau.pet.model.Pet;
import anton.kaliadau.pet.repository.PetRepository;
import anton.kaliadau.pet.service.PetService;
import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class PetServiceImpl implements PetService {
    private final ReactiveMongoTemplate mongoTemplate;
    private final PetRepository petRepository;

    @Override
    public Mono<Pet> save(Pet pet) {
        return petRepository.save(pet);
    }

    @Override
    public Mono<Pet> getById(ObjectId id) {
        return mongoTemplate.findById(id, Pet.class);
    }
}
