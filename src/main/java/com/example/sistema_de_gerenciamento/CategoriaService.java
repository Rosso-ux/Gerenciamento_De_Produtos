package com.example.sistema_de_gerenciamento;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public Categoria save(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public Iterable<Categoria> saveAll(Iterable<Categoria> categorias) {
        return categoriaRepository.saveAll(categorias);
    }

    public Optional<Categoria> findById(Integer id) {
        return categoriaRepository.findById(id);
    }

    public Iterable<Categoria> findAll() {
        return categoriaRepository.findAll();
    }

    public void delete(Integer id) {
        categoriaRepository.deleteById(id);
    }
}