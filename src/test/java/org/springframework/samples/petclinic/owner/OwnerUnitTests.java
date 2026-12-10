package org.springframework.samples.petclinic.owner;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/**
 * Tests unitaires purs (sans contexte Spring) pour Owner, Pet et PetType.
 */
class OwnerUnitTests {

	@Test
	void shouldAddNewPetToOwner() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setName("Leo");

		owner.addPet(pet);

		assertThat(owner.getPets()).hasSize(1);
		assertThat(owner.getPet("Leo")).isNotNull();
	}

	@Test
	void shouldReturnNullWhenPetNotFound() {
		Owner owner = new Owner();

		assertThat(owner.getPet("Unknown")).isNull();
	}

	@Test
	void shouldFindPetIgnoringCase() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setName("Basil");
		owner.addPet(pet);

		assertThat(owner.getPet("basil")).isNotNull();
	}

	@Test
	void shouldStoreOwnerPersonalData() {
		Owner owner = new Owner();
		owner.setFirstName("George");
		owner.setLastName("Franklin");
		owner.setAddress("110 W. Liberty St.");
		owner.setCity("Madison");
		owner.setTelephone("6085551023");

		assertThat(owner.getFirstName()).isEqualTo("George");
		assertThat(owner.getLastName()).isEqualTo("Franklin");
		assertThat(owner.getAddress()).isEqualTo("110 W. Liberty St.");
		assertThat(owner.getCity()).isEqualTo("Madison");
		assertThat(owner.getTelephone()).isEqualTo("6085551023");
	}

	@Test
	void shouldStorePetData() {
		Pet pet = new Pet();
		PetType type = new PetType();
		type.setName("cat");
		pet.setName("Leo");
		pet.setType(type);

		assertThat(pet.getName()).isEqualTo("Leo");
		assertThat(pet.getType().getName()).isEqualTo("cat");
	}

}
