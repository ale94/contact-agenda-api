package com.ale94.contact_manager_api.services;

import java.util.List;

import com.ale94.contact_manager_api.entities.ContactEntity;

public interface ContactService {

    List<ContactEntity> getAll();

    ContactEntity getById(Long id);

    ContactEntity save(ContactEntity entity);

    ContactEntity update(Long id, ContactEntity entity);

    void delete(Long id);

}
