
package com.rmn.eatwise_backend.controller;

import com.rmn.eatwise_backend.entity.User;
import com.rmn.eatwise_backend.model.UserResponse;
import com.rmn.eatwise_backend.service.UserService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<UserResponse> getAll() {
        return service.getAll()
                .stream()
                .map(UserResponse::new)
                .toList();
    }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable Integer id) {
        return new UserResponse(service.getById(id));
    }

    @PostMapping
    public UserResponse create(@RequestBody User user) {
        return new UserResponse(service.create(user));
    }

    @PutMapping("/{id}")
    public UserResponse update(
            @PathVariable Integer id,
            @RequestBody User user) {
        return new UserResponse(service.update(id, user));
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "User deleted successfully";
    }
}
