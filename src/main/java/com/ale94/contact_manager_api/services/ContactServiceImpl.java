package com.ale94.contact_manager_api.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ale94.contact_manager_api.entities.ContactEntity;
import com.ale94.contact_manager_api.repositories.ContactRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Transactional
@Service
public class ContactServiceImpl implements ContactService {

    private final ContactRepository repository;

    @Override
    public List<ContactEntity> getAll() {
        return repository.findAll();
    }

    @Override
    public ContactEntity getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public ContactEntity save(ContactEntity entity) {
        return repository.save(entity);
    }

    @Override
    public ContactEntity update(Long id, ContactEntity entity) {
        var contactToUpdate = repository.findById(id).orElseThrow();
        contactToUpdate.setName(entity.getName());
        contactToUpdate.setPhone(entity.getPhone());
        contactToUpdate.setEmail(entity.getEmail());
        contactToUpdate.setAddress(entity.getAddress());
        return this.repository.save(contactToUpdate);
    }

    @Override
    public void delete(Long id) {
        var contactToDelete = repository.findById(id).orElseThrow();
        repository.delete(contactToDelete);
    }

}
