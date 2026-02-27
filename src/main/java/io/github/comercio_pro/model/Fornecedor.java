package io.github.comercio_pro.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "tb_fornecedor")
@Data
public class Fornecedor {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @org.hibernate.annotations.JdbcTypeCode(java.sql.Types.VARCHAR)
    @Column(columnDefinition = "VARCHAR(36)")
    private UUID idFornecedor;

    @Column(nullable = false, length = 150)
    private String razaoSocial;

    @Column(nullable = false, length = 18)
    private String cnpj;

    @Column(length = 100)
    private String contato;

    @Column(length = 150)
    private String email;
}
