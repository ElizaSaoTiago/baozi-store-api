# Especificação da API Baozi Store

## Situação fictícia

A Baozi Store vende um único tipo de pãozinho chinês: Baozi Tradicional. A cliente **Eliza São Tiago5214835**, cadastrada em **09/11/2026**, compra quatro unidades do produto, vendido por R$ 8,50 cada. O produto está disponível em estoque.

## Entidades

| Entidade | Campos |
| --- | --- |
| Cliente | `id` (Long), `nome` (String), `clienteDesde` (LocalDate) |
| Produto | `id` (Long), `nome` (String), `preco` (BigDecimal), `estoque` (Boolean) |
| Pedido | `id` (Long), `clienteId` (Long), `produtoId` (Long), `quantidade` (Integer) |

No banco, `Pedido` possui relacionamentos JPA `ManyToOne` para `Cliente` e `Produto`. A API recebe e devolve os IDs relacionados no JSON do pedido.

## Endpoints

| Método | Endpoint | Finalidade |
| --- | --- | --- |
| POST | `/api/clientes` | Cadastrar cliente |
| GET | `/api/clientes` | Listar clientes |
| GET | `/api/clientes/{id}` | Consultar cliente por ID |
| PUT | `/api/clientes/{id}` | Atualizar cliente |
| DELETE | `/api/clientes/{id}` | Excluir cliente |
| POST | `/api/produtos` | Cadastrar produto |
| GET | `/api/produtos` | Listar produtos |
| GET | `/api/produtos/{id}` | Consultar produto por ID |
| PUT | `/api/produtos/{id}` | Atualizar produto |
| DELETE | `/api/produtos/{id}` | Excluir produto |
| POST | `/api/pedidos` | Registrar pedido |
| GET | `/api/pedidos` | Listar pedidos |
| GET | `/api/pedidos/{id}` | Consultar pedido por ID |
| PUT | `/api/pedidos/{id}` | Atualizar pedido |
| DELETE | `/api/pedidos/{id}` | Excluir pedido |

Os endpoints usam JSON. A data `LocalDate` deve seguir o formato ISO `yyyy-MM-dd`, por exemplo `2026-11-09`. O H2 configurado é em memória e reinicia vazio ao iniciar novamente a aplicação.

### Respostas HTTP

- `POST`: `201 Created` com o registro criado em JSON.
- `GET`: `200 OK` com o registro solicitado ou a lista em JSON.
- `PUT`: `200 OK` com o registro atualizado em JSON.
- `DELETE`: `204 No Content`, sem corpo de resposta.
- Consulta de ID inexistente: `404 Not Found`.

O pedido valida a existência do cliente e do produto informados. A quantidade deve ser maior que zero; caso contrário, a API responde `400 Bad Request`.

## Exemplos de JSON

Cliente:

```json
{
  "nome": "Eliza São Tiago5214835",
  "clienteDesde": "2026-11-09"
}
```

Produto:

```json
{
  "nome": "Baozi Tradicional",
  "preco": 8.50,
  "estoque": true
}
```

Pedido (os IDs são preenchidos pelo Postman a partir das respostas de cadastro):

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 4
}
```
