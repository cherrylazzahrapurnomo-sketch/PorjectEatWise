
package com.rmn.eatwise_backend.controller;

import com.rmn.eatwise_backend.entity.Address;
import com.rmn.eatwise_backend.service.AddressService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    private final AddressService service;

    public AddressController(AddressService service) {
        this.service = service;
    }

    @GetMapping
    public List<Address> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Address getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    public Address create(@RequestBody Address address) {
        return service.create(address);
    }

    @PutMapping("/{id}")
    public Address update(@PathVariable Integer id, @RequestBody Address address) {
        return service.update(id, address);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "Address deleted successfully";
    }
}
