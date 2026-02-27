package io.github.comercio_pro.service;

import io.github.comercio_pro.model.Categoria;
import io.github.comercio_pro.model.Fornecedor;
import io.github.comercio_pro.model.Produto;
import io.github.comercio_pro.repository.CategoriaRepository;
import io.github.comercio_pro.repository.FornecedorRepository;
import io.github.comercio_pro.repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final CategoriaRepository categoriaRepository;
    private final FornecedorRepository  fornecedorRepository;

    public ProdutoService(ProdutoRepository produtoRepository, CategoriaRepository categoriaRepository, FornecedorRepository fornecedorRepository) {
        this.produtoRepository = produtoRepository;
        this.categoriaRepository = categoriaRepository;
        this.fornecedorRepository = fornecedorRepository;
    }

    @Transactional
    public Produto salvarProduto(Produto produto) {
        if (produto.getCategoria() != null && produto.getCategoria().getIdCategoria() != null) {
            Categoria categoriaCompleta = categoriaRepository.findById(produto.getCategoria().getIdCategoria())
                    .orElseThrow(() -> new IllegalArgumentException("Categoria não encontrada!"));
            produto.setCategoria(categoriaCompleta);
        }

        if (produto.getFornecedor() != null && produto.getFornecedor().getIdFornecedor() != null) {
            Fornecedor fornecedorCompleto = fornecedorRepository.findById(produto.getFornecedor().getIdFornecedor())
                    .orElseThrow(() -> new IllegalArgumentException("Fornecedor não encontrado!"));
            produto.setFornecedor(fornecedorCompleto);
        }

        return produtoRepository.save(produto);
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    public Produto buscarProdutoPorId(UUID id) {
        return produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public List<Produto> listarEstoque() {
        return produtoRepository.findAll()
                .stream()
                .filter(p -> p.getEstoqueAtual() <= p.getEstoqueMinimo()).toList();
    }
}
