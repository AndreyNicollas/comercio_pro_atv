package io.github.comercio_pro.service;

import io.github.comercio_pro.model.Movimentacao;
import io.github.comercio_pro.model.Produto;
import io.github.comercio_pro.repository.MovimentacaoRepository;
import io.github.comercio_pro.repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final ProdutoRepository produtoRepository;

    public MovimentacaoService(MovimentacaoRepository movimentacaoRepository, ProdutoRepository produtoRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.produtoRepository = produtoRepository;
    }

    @Transactional
    public Movimentacao registrarMovimentacao(Movimentacao movimentacao) {
        Produto produto = produtoRepository.findById(movimentacao.getProduto().getIdProduto())
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado"));

        if ("Entrada".equalsIgnoreCase(movimentacao.getTipoMovimentacao())) {
            produto.setEstoqueAtual(produto.getEstoqueAtual() + movimentacao.getQuantidade());

        } else if ("Saída".equalsIgnoreCase(movimentacao.getTipoMovimentacao()) || "Saida".equalsIgnoreCase(movimentacao.getTipoMovimentacao())) {
            if (produto.getEstoqueAtual() < movimentacao.getQuantidade()) {
                throw new IllegalArgumentException("Estoque insuficiente para realizar esta saída!");
            }
            produto.setEstoqueAtual(produto.getEstoqueAtual() - movimentacao.getQuantidade());

        } else {
            throw new IllegalArgumentException("Tipo de movimentação inválido. Utilize 'Entrada' ou 'Saída'.");
        }

        if (movimentacao.getDataHora() == null) {
            movimentacao.setDataHora(LocalDateTime.now());
        }

        produtoRepository.save(produto);
        return movimentacaoRepository.save(movimentacao);
    }

    public List<Movimentacao> listarTodasMovimentacoes() {
        return movimentacaoRepository.findAll();
    }
}
