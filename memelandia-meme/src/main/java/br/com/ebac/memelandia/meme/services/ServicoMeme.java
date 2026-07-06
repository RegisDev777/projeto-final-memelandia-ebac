package br.com.ebac.memelandia.meme.services;

import br.com.ebac.memelandia.meme.entities.Meme;
import br.com.ebac.memelandia.meme.repositories.RepositorioMeme;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicoMeme {
    @Autowired
    private RepositorioMeme repositorioMeme;

    public Meme novoMeme(Meme meme) { return repositorioMeme.save(meme); }
    public List<Meme> listaTodosMemes() { return repositorioMeme.findAll(); }
}
