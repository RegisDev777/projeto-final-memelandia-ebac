package br.com.ebac.memelandia.meme.repositories;

import br.com.ebac.memelandia.meme.entities.Meme;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioMeme extends JpaRepository<Meme, Long> {
}
