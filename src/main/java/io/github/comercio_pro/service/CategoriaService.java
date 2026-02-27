package io.github.comercio_pro.service;

import io.github.comercio_pro.model.Categoria;
import io.github.comercio_pro.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository  categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public Categoria salvarCategoria(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public List<Categoria>  listarCategorias() {
        return categoriaRepository.findAll();
    }
}
