package com.example.lavaJa.controllers;

import com.example.lavaJa.domain.usuario.Usuario;
import com.example.lavaJa.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/lavaJa")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public ResponseEntity<String> getUser(){
        return ResponseEntity.ok("Bem-vindo ao LavaJá!");
    }

    @PostMapping("/usuarios")
    public Usuario cadastrarUsuario(@RequestBody Usuario usuario){
        return usuarioRepository.save(usuario);
    }


    @GetMapping("/usuarios")
    public List<Usuario> listarUsuarios(){
        List<Usuario> usuarios = usuarioRepository.findAll();
        return usuarios;
    }

    @GetMapping("/usuarios/{id}")
    public Optional<Usuario> listarPeloId(@PathVariable("id") String id){
        return usuarioRepository.findById(id);
    }

    @PutMapping("/usuarios/{id}")
    public Usuario atualizarUsuario(@PathVariable("id") String id, @RequestBody Usuario usuario){
        usuario.setId(id);
        usuarioRepository.save(usuario);
        return usuario;
    }

    @DeleteMapping("/usuarios/{id}")
    public void excluirUsuario(@PathVariable("id") String id){
        usuarioRepository.deleteById((id));
    }

}
