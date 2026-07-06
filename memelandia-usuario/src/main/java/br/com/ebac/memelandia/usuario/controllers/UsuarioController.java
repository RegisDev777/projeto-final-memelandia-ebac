package br.com.ebac.memelandia.usuario.controllers;

import br.com.ebac.memelandia.usuario.entities.Usuario;
import br.com.ebac.memelandia.usuario.services.ServicoUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/memelandia")
public class UsuarioController {

    @Autowired
    private ServicoUsuario servicoUsuario;

    @GetMapping("/usuarios")
    public List<Usuario> buscaUsuarios() {
        return servicoUsuario.listaTodosUsuarios();
    }

    @PostMapping("/usuarios")
    public Usuario novoUsuario(@RequestBody Usuario usuario) {
        return servicoUsuario.novoUsuario(usuario);
    }

    @PutMapping("/usuarios/{id}")
    public Usuario atualizaUsuario(@PathVariable Long id, @RequestBody Usuario usuario) {
        return servicoUsuario.atualizaUsuario(id, usuario);
    }
}
