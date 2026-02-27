package io.github.comercio_pro.service;

import io.github.comercio_pro.model.Fornecedor;
import io.github.comercio_pro.repository.FornecedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FornecedorService {

    private final FornecedorRepository fornecedorRepository;

    public FornecedorService(FornecedorRepository fornecedorRepository) {
        this.fornecedorRepository = fornecedorRepository;
    }

    public Fornecedor salvarFornecedor(Fornecedor fornecedor) {
        return fornecedorRepository.save(fornecedor);
    }

    public List<Fornecedor>  listarFornecedores() {
        return fornecedorRepository.findAll();
    }
}
