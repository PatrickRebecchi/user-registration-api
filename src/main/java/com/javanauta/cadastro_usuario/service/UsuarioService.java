package com.javanauta.cadastro_usuario.service;

import com.javanauta.cadastro_usuario.entity.Usuario;
import com.javanauta.cadastro_usuario.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    //  Criar
    public Usuario salvarUsuario(Usuario usuario){
        return repository.save(usuario);
    }

    //Buscar todos os usurios
    public List<Usuario> buscarTodosOsUsurio(){
        return repository.findAll();
    }


    //  Buscar por ID
    public Usuario buscarUsuarioPorId(Integer id){
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }

    //  Buscar por Email
    public Usuario buscarUsuarioPorEmail(String email){
        return repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email não encontrado"));
    }

    //  Buscar por Nome
    public List<Usuario> buscarUsuarioPorNome(String nome){
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    //  Deletar por ID (padrão REST)
    public void deletarUsuarioPorId(Integer id){
        if(!repository.existsById(id)){
            throw new RuntimeException("Usuário não encontrado");
        }
        repository.deleteById(id);
    }

    //  Atualizar por ID
    public Usuario atualizarUsuarioPorId(Integer id, Usuario usuario){

        Usuario usuarioEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if(usuario.getEmail() != null){
            usuarioEntity.setEmail(usuario.getEmail());
        }

        if(usuario.getNome() != null){
            usuarioEntity.setNome(usuario.getNome());
        }

        return repository.save(usuarioEntity);
    }
}
