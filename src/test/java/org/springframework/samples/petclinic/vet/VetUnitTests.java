package org.springframework.samples.petclinic.vet;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/**
 * Tests unitaires purs (sans contexte Spring) pour Vet et Specialty.
 */
class VetUnitTests {

	@Test
	void shouldHaveNoSpecialtyByDefault() {
		Vet vet = new Vet();

		assertThat(vet.getNrOfSpecialties()).isZero();
		assertThat(vet.getSpecialties()).isEmpty();
	}

	@Test
	void shouldAddSpecialtyToVet() {
		Vet vet = new Vet();
		Specialty radiology = new Specialty();
		radiology.setName("radiology");

		vet.addSpecialty(radiology);

		assertThat(vet.getNrOfSpecialties()).isEqualTo(1);
		assertThat(vet.getSpecialties()).extracting(Specialty::getName).containsExactly("radiology");
	}

	@Test
	void shouldStoreVetName() {
		Vet vet = new Vet();
		vet.setFirstName("James");
		vet.setLastName("Carter");

		assertThat(vet.getFirstName()).isEqualTo("James");
		assertThat(vet.getLastName()).isEqualTo("Carter");
	}

}
