
package com.rmn.eatwise_backend.model;

import com.rmn.eatwise_backend.entity.User;

public class UserResponse {

    private Integer id;
    private String nama;
    private String email;

    public UserResponse(User user) {
        this.id = user.getId();
        this.nama = user.getNama();
        this.email = user.getEmail();
    }

    public Integer getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getEmail() {
        return email;
    }
}
