# Baozi Store API

API REST de estudo para controlar clientes, produtos e pedidos da Baozi Store.

## Tecnologias

- Java 27 (JDK)
- Spring Boot 4.0.10
- Spring MVC e Spring Data JPA
- H2 em memória
- Apache Maven 3.9.9, baixado pelo Maven Wrapper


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

Produto: `Baozi Tradicional`, preço `8,50`, estoque disponível (`true`).

Pedido: quatro unidades do produto.



