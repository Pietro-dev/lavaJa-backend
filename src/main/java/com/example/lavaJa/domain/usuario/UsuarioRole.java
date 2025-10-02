package com.example.lavaJa.domain.usuario;

public enum UsuarioRole {
    ADMIN("admin"),
    ESTABELECIMENTO("estabelecimento"),
    CLIENTE("cliente");

    private String role;

    UsuarioRole(String role){
        this.role = role;
    }

    public String getRole(){
        return role;
    }
}
