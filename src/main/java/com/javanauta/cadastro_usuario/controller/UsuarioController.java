package com.javanauta.cadastro_usuario.controller;

import com.javanauta.cadastro_usuario.service.UsuarioService;
import com.javanauta.cadastro_usuario.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    //  Criar
    @PostMapping
    public ResponseEntity<Usuario> salvarUsuario(@RequestBody Usuario usuario){
        return ResponseEntity.status(201)
                .body(usuarioService.salvarUsuario(usuario));
    }

    @GetMapping
    public  ResponseEntity<List<Usuario>> buscarTodosOsUsurio(){
        return ResponseEntity.ok(usuarioService.buscarTodosOsUsurio());
    }

    //  Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarUsuarioPorId(@PathVariable Integer id){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorId(id));
    }

    //  Buscar por Email
    @GetMapping("/email/{email}")
    public ResponseEntity<Usuario> buscarUsuarioPorEmail(@PathVariable String email){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email));
    }

    //  Buscar por Nome
    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<Usuario>> buscarUsuarioPorNome(@PathVariable String nome){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorNome(nome));
    }

    //  Atualizar
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> atualizarUsuarioPorId(@PathVariable Integer id,
                                                         @RequestBody Usuario usuario){
        return ResponseEntity.ok(usuarioService.atualizarUsuarioPorId(id, usuario));
    }

    //  Deletar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuarioPorId(@PathVariable Integer id){
        usuarioService.deletarUsuarioPorId(id);
        return ResponseEntity.noContent().build();
    }
}