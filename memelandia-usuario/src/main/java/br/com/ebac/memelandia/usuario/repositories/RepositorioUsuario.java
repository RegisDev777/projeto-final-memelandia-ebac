package br.com.ebac.memelandia.usuario.repositories;

import br.com.ebac.memelandia.usuario.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioUsuario extends JpaRepository<Usuario, Long> {
}
