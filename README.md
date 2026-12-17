# Mostruário de Produtos

API REST para o mostruário de produtos de uma barbearia: perfumes, relógios e acessórios. O barbeiro cadastra e atualiza os produtos, e os clientes consultam a vitrine pelo celular.

> Projeto em desenvolvimento.

## Tecnologias

- Java 21
- Spring Boot 4 (Web, Data JPA, Validation)
- Maven
- Lombok
- H2 (banco em memória, apenas para desenvolvimento)

## Como rodar

Pré-requisito: JDK 21 instalado.

```
git clone https://github.com/RigBoney/mostruario-de-produtos
cd mostruario-perfumes
.\mvnw.cmd spring-boot:run
```

A API sobe na porta definida em `src/main/resources/application.properties` (hoje, `8081`).

Como o banco é em memória, os dados somem toda vez que a aplicação para. Ao subir, uma classe de carga inicial (`RunnerProdutos`) cadastra alguns produtos de exemplo.

## Endpoints

| Método | Caminho | O que faz |
|--------|---------|-----------|
| GET | `/produtos` | Lista os produtos, com filtros opcionais |
| GET | `/produtos/{id}` | Busca um produto pelo id (404 se não existir) |
| POST | `/produtos` | Cadastra um produto |
| PUT | `/produtos/{id}` | Atualiza um produto (404 se não existir) |
| DELETE | `/produtos/{id}` | Remove um produto (204 em caso de sucesso) |

### Filtros da listagem

Todos são opcionais e podem ser combinados:

| Parâmetro | Tipo | Comportamento |
|-----------|------|---------------|
| `categoria` | `PERFUME`, `RELOGIO` ou `ACESSORIO` | Produtos da categoria |
| `nome` | texto | Busca por pedaço do nome, sem diferenciar maiúsculas |
| `marca` | texto | Busca por pedaço da marca, sem diferenciar maiúsculas |
| `disponivel` | `true` ou `false` | Produtos disponíveis ou indisponíveis |

Exemplo:

```
GET /produtos?categoria=PERFUME&marca=boti
```

### Cadastro de produto

```
POST /produtos
Content-Type: application/json

{
    "nome": "Celebre",
    "marca": "oBoticario",
    "preco": 139.90,
    "descricao": "Perfume masculino",
    "disponivel": true,
    "categoria": "PERFUME"
}
```

Regras de validação: `nome`, `marca` e `descricao` não podem ser vazios, `preco` deve ser maior que zero e `categoria` é obrigatória. Dados inválidos retornam `400`.

## Estrutura

```
controller/   endpoints da API
model/        entidade Produtos e enum de categorias
repository/   acesso ao banco (Spring Data JPA)
config/       carga inicial de dados de teste
```

## Status

- [x] Entidade `Produtos` com categoria
- [x] CRUD completo
- [x] Validação dos dados
- [x] Filtros por categoria, nome, marca e disponibilidade
- [x] Carga inicial de produtos de teste
- [ ] Campo de foto do produto
- [ ] Front-end responsivo (HTML, CSS e JavaScript)
- [ ] Migração para PostgreSQL
- [ ] Autenticação do administrador
- [ ] Upload de fotos
