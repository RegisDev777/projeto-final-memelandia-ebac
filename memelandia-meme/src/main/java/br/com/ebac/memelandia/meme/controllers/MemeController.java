package br.com.ebac.memelandia.meme.controllers;

import br.com.ebac.memelandia.meme.entities.Meme;
import br.com.ebac.memelandia.meme.services.ServicoMeme;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/memelandia")
public class MemeController {
    @Autowired
    private ServicoMeme servicoMeme;

    @GetMapping("/memes")
    public List<Meme> buscaMemes() { return servicoMeme.listaTodosMemes(); }

    @PostMapping("/memes")
    public Meme novoMeme(@RequestBody Meme meme) { return servicoMeme.novoMeme(meme); }
}
