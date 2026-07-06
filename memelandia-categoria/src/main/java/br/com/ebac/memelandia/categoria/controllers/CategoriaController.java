package br.com.ebac.memelandia.categoria.controllers;

import br.com.ebac.memelandia.categoria.entities.CategoriaMeme;
import br.com.ebac.memelandia.categoria.services.ServicoCategoria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/memelandia")
public class CategoriaController {

    @Autowired
    private ServicoCategoria servicoCategoria;

    @GetMapping("/categorias")
    public List<CategoriaMeme> buscaCategorias() {
        return servicoCategoria.listaTodasCategorias();
    }

    @PostMapping("/categorias")
    public CategoriaMeme novaCategoria(@RequestBody CategoriaMeme categoriaMeme) {
        return servicoCategoria.novaCategoriaMeme(categoriaMeme);
    }
}
