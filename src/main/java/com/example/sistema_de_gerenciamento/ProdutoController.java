package com.example.sistema_de_gerenciamento;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public Produto criar(@RequestBody Produto produto) {
        return produtoService.save(produto);
    }

    @GetMapping
    public Page<Produto> listar(
            @RequestParam(defaultValue = "") String nome,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "asc") String ordem) {

        Sort sort = ordem.equalsIgnoreCase("desc")
                ? Sort.by("nome").descending()
                : Sort.by("nome").ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        if (nome.isEmpty()) {
            return produtoService.listar(pageable);
        }

        return produtoService.buscarPorNome(nome, pageable);
    }

    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Integer id) {
        return produtoService.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Integer id) {
        produtoService.delete(id);
    }
}