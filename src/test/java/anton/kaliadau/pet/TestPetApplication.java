package anton.kaliadau.pet;

import org.springframework.boot.SpringApplication;

public class TestPetApplication {

	static void main(String[] args) {
		SpringApplication.from(PetApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
