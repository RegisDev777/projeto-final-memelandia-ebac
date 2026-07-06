package br.com.ebac.memelandia.categoria.repositories;

import br.com.ebac.memelandia.categoria.entities.CategoriaMeme;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioCategoriaMeme extends JpaRepository<CategoriaMeme, Long> {
}
