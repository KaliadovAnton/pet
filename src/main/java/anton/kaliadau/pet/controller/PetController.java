package anton.kaliadau.pet.controller;

import anton.kaliadau.pet.model.Pet;
import anton.kaliadau.pet.service.PetService;
import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/pet")
public class PetController {

    private final PetService petService;

    @GetMapping("/{id}")
    public Mono<Pet> hello(@PathVariable ObjectId id) {
        return petService.getById(id);
    }

    @PostMapping
    public Mono<Pet> save(@RequestBody Pet pet) {
        return petService.save(pet);
    }
}
