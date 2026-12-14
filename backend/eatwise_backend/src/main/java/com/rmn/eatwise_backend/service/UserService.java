
package com.rmn.eatwise_backend.service;

import com.rmn.eatwise_backend.entity.User;
import com.rmn.eatwise_backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> getAll() {
        return repository.findAll();
    }

    public User getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
    }

    public User create(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user);
    }

    public User update(Integer id, User updated) {
        User existing = getById(id);

        existing.setNama(updated.getNama());
        existing.setEmail(updated.getEmail());
        existing.setPassword(passwordEncoder.encode(updated.getPassword()));

        return repository.save(existing);
    }

    public void delete(Integer id) {
        User existing = getById(id);
        repository.delete(existing);
    }
}
