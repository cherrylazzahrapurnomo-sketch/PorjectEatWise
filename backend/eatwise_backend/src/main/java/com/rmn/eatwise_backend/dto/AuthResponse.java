
package com.rmn.eatwise_backend.dto;

public class AuthResponse {

    private String token;
    private String type;
    private Integer id;
    private String nama;
    private String email;

    public AuthResponse(
            String token,
            String type,
            Integer id,
            String nama,
            String email) {
        this.token = token;
        this.type = type;
        this.id = id;
        this.nama = nama;
        this.email = email;
    }

    public String getToken() {
        return token;
    }

    public String getType() {
        return type;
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
