package com.ale94.contact_manager_api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ale94.contact_manager_api.entities.ContactEntity;

public interface ContactRepository extends JpaRepository<ContactEntity, Long> {

}
