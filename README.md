# 📦 ComércioPro - API de Gerenciamento de Estoque

> Projeto acadêmico focado na Modelagem de Entidade e Relacionamento e desenvolvimento de uma API RESTful utilizando Spring Boot e Banco de dados MySQL.

## 🎯 Sobre o Projeto
O **ComércioPro** é um sistema de back-end desenvolvido para gerenciar o estoque de um comércio. A aplicação permite o cadastro de produtos, categorias e fornecedores, além de registrar o histórico de movimentações (entradas e saídas), garantindo a consistência do estoque atual através de regras de negócio automatizadas.

## 🚀 Tecnologias Utilizadas
* **Java 21**
* **Spring Boot (v4.0.3)**
* **Spring Data JPA / Hibernate**
* **MySQL 8**
* **Lombok** (Para redução de boilerplate)
* **Maven**

## ⚙️ Funcionalidades e Regras de Negócio
- [x] **CRUD Completo:** Gerenciamento de Produtos, Categorias e Fornecedores.
- [x] **Segurança de IDs:** Utilização de `UUID` legíveis para as chaves primárias, evitando a exposição de dados sequenciais.
- [x] **Controle de Estoque Automatizado:** Ao registrar uma movimentação de "Entrada" ou "Saída", o sistema automaticamente vai até a tabela de Produtos, calcula a nova quantidade e atualiza o `estoqueAtual`.
- [x] **Validação de Estoque Negativo:** O sistema bloqueia movimentações de "Saída" caso a quantidade solicitada seja maior que o estoque atual disponível, retornando um erro `400 Bad Request`.
- [x] **Alerta de Reposição:** Endpoint exclusivo (`/api/produtos/estoque-critico`) que lista apenas os produtos que atingiram ou estão abaixo do `estoqueMinimo`.
- [x] **Transações Seguras:** Uso da anotação `@Transactional` para garantir o *rollback* em caso de falha durante as operações de movimentação.

## 🗄️ Modelagem do Banco de Dados
A API reflete exatamente o Diagrama Entidade-Relacionamento (ER) projetado na primeira etapa do trabalho, contendo as relações:
* `Categoria (1) -> Produto (N)`
* `Fornecedor (1) -> Produto (N)`
* `Produto (1) -> Movimentacao (N)`

## 🛠️ Como rodar o projeto localmente

### Pré-requisitos
* Java 21+ instalado.
* MySQL Server rodando localmente (porta padrão 3306).
* Uma IDE (IntelliJ, Eclipse, VS Code) ou Maven instalado no terminal.
