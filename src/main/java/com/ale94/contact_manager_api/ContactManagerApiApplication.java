package com.ale94.contact_manager_api;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.ale94.contact_manager_api.entities.ContactEntity;
import com.ale94.contact_manager_api.repositories.ContactRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@SpringBootApplication
public class ContactManagerApiApplication implements CommandLineRunner {

	private final ContactRepository repository;

	public static void main(String[] args) {
		SpringApplication.run(ContactManagerApiApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		repository.save(ContactEntity.builder()
				.name("John Doe")
				.phone("1234567890")
				.email("john.doe@example.com")
				.address("742 Evergreen Terrace")
				.build());

		repository.save(ContactEntity.builder()
				.name("Jane Smith")
				.phone("9876543210")
				.email("jane.smith@example.com")
				.address("221B Baker Street")
				.build());

		repository.save(ContactEntity.builder()
				.name("Michael Johnson")
				.phone("5551122334")
				.email("michael.johnson@example.com")
				.address("1600 Pennsylvania Avenue NW")
				.build());

		repository.save(ContactEntity.builder()
				.name("Emily Brown")
				.phone("4445566778")
				.email("emily.brown@example.com")
				.address("10 Downing Street")
				.build());

		repository.save(ContactEntity.builder()
				.name("David Wilson")
				.phone("3332211445")
				.email("david.wilson@example.com")
				.address("1 Infinite Loop")
				.build());
	}

}
