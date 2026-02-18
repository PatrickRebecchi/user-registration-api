package com.javanauta.cadastro_usuario.repository;

import com.javanauta.cadastro_usuario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);


    Optional<Usuario> findById(Integer id);

    List<Usuario> findAll();

    List<Usuario> findByNomeContainingIgnoreCase(String nome);


}
