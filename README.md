# Baozi Store API

API REST de estudo para controlar clientes, produtos e pedidos da Baozi Store.

## Tecnologias

- Java 27 (JDK já disponível no ambiente usado para desenvolver o projeto)
- Spring Boot 4.0.10
- Spring MVC e Spring Data JPA
- H2 em memória
- Apache Maven 3.9.9, baixado pelo Maven Wrapper

O Spring Boot 4.0.10 suporta Java até a versão 27. O Maven Wrapper usa o `java` disponível no Windows e baixa o Maven para o cache do usuário na primeira execução. Não é necessário instalar Maven globalmente nem alterar `PATH` ou `JAVA_HOME`.

## Executar

Abra o terminal do VS Code dentro da pasta `baozi-store` e rode:

```powershell
.\mvnw.cmd spring-boot:run
```

Para compilar e empacotar:

```powershell
.\mvnw.cmd clean package
```

A API ficará disponível em `http://localhost:8080`. O banco H2 em memória começa vazio sempre que a aplicação é iniciada e mantém os dados enquanto ela estiver rodando.

## Rotas

| Entidade | Base | Operações |
| --- | --- | --- |
| Cliente | `/api/clientes` | POST, GET, GET `/{id}`, PUT `/{id}`, DELETE `/{id}` |
| Produto | `/api/produtos` | POST, GET, GET `/{id}`, PUT `/{id}`, DELETE `/{id}` |
| Pedido | `/api/pedidos` | POST, GET, GET `/{id}`, PUT `/{id}`, DELETE `/{id}` |

As respostas são JSON. Pedidos recebem e retornam `clienteId`, `produtoId` e `quantidade`; no banco, cliente e produto são relacionamentos JPA.

## Dados do estudo de caso

Cliente: `Eliza São Tiago5214835`, cadastro em `2026-11-09`.

Produto: `Baozi Tradicional`, preço `8.50`, estoque disponível (`true`).

Pedido: quatro unidades do produto.

## Testes pelo Postman

Importe `docs/postman/Baozi Store API.postman_collection.json` pela interface do Postman. Execute as pastas na ordem apresentada: criar registros, listar, consultar por ID, atualizar e excluir. A coleção salva os IDs devolvidos pelos cadastros e os usa nos pedidos seguintes. A exclusão remove primeiro o pedido, depois o produto e o cliente, respeitando os relacionamentos.

Com a aplicação iniciada, use `http://localhost:8080`. Como o H2 é em memória, reinicie a sequência pelos três cadastros sempre que reiniciar a API. A coleção de trabalho do Postman e seus metadados locais não são necessários para compilar o projeto e ficam excluídos do Git.

## Repositório

Este projeto está publicado em um repositório privado: https://github.com/ElizaSaoTiago/baozi-store-api
