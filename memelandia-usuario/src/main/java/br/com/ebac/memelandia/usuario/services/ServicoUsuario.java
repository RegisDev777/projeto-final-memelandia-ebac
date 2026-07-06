package br.com.ebac.memelandia.usuario.services;

import br.com.ebac.memelandia.usuario.entities.Usuario;
import br.com.ebac.memelandia.usuario.repositories.RepositorioUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicoUsuario {
    @Autowired
    private RepositorioUsuario repositorioUsuario;

    public Usuario novoUsuario(Usuario usuario) {
        return repositorioUsuario.save(usuario);
    }

    public List<Usuario> listaTodosUsuarios() {
        return repositorioUsuario.findAll();
    }

    public Usuario atualizaUsuario(Long id, Usuario usuarioAtualizado) {
        Optional<Usuario> usuarioExistente = repositorioUsuario.findById(id);
        if (usuarioExistente.isPresent()) {
            Usuario usuario = usuarioExistente.get();
            usuario.setNome(usuarioAtualizado.getNome());
            usuario.setEmail(usuarioAtualizado.getEmail());
            usuario.setDataCadastro(usuarioAtualizado.getDataCadastro());
            return repositorioUsuario.save(usuario);
        }
        throw new RuntimeException("Usuário não encontrado");
    }
}
