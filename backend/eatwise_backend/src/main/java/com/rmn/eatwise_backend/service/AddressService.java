
package com.rmn.eatwise_backend.service;

import com.rmn.eatwise_backend.entity.Address;
import com.rmn.eatwise_backend.repository.AddressRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class AddressService {

    private final AddressRepository repository;

    public AddressService(AddressRepository repository) {
        this.repository = repository;
    }

    public List<Address> getAll() {
        return repository.findAll();
    }

    public Address getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Address not found"));
    }

    public Address create(Address address) {
        return repository.save(address);
    }

    public Address update(Integer id, Address updated) {
        Address existing = getById(id);

        existing.setUserId(updated.getUserId());
        existing.setRecipientName(updated.getRecipientName());
        existing.setPhone(updated.getPhone());
        existing.setFullAddress(updated.getFullAddress());
        existing.setCity(updated.getCity());
        existing.setNotes(updated.getNotes());

        return repository.save(existing);
    }

    public void delete(Integer id) {
        Address existing = getById(id);
        repository.delete(existing);
    }
}
