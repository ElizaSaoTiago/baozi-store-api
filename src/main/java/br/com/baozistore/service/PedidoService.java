package br.com.baozistore.service;

import br.com.baozistore.dto.PedidoRequest;
import br.com.baozistore.dto.PedidoResponse;
import br.com.baozistore.model.Cliente;
import br.com.baozistore.model.Pedido;
import br.com.baozistore.model.Produto;
import br.com.baozistore.repository.ClienteRepository;
import br.com.baozistore.repository.PedidoRepository;
import br.com.baozistore.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository pedidoRepository,
                         ClienteRepository clienteRepository,
                         ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    @Transactional
    public PedidoResponse criar(PedidoRequest request) {
        validar(request);
        return PedidoResponse.from(pedidoRepository.save(montarPedido(request)));
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> listar() {
        return pedidoRepository.findAll().stream().map(PedidoResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public PedidoResponse consultar(Long id) {
        return PedidoResponse.from(buscar(id));
    }

    @Transactional
    public PedidoResponse atualizar(Long id, PedidoRequest request) {
        validar(request);
        Pedido pedido = buscar(id);
        Pedido dados = montarPedido(request);
        pedido.setCliente(dados.getCliente());
        pedido.setProduto(dados.getProduto());
        pedido.setQuantidade(dados.getQuantidade());
        return PedidoResponse.from(pedidoRepository.save(pedido));
    }

    @Transactional
    public void excluir(Long id) {
        pedidoRepository.delete(buscar(id));
    }

    private Pedido montarPedido(PedidoRequest request) {
        Cliente cliente = clienteRepository.findById(request.clienteId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
        Produto produto = produtoRepository.findById(request.produtoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));
        return new Pedido(null, cliente, produto, request.quantidade());
    }

    private Pedido buscar(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado"));
    }

    private void validar(PedidoRequest request) {
        if (request == null || request.clienteId() == null || request.produtoId() == null
                || request.quantidade() == null || request.quantidade() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Informe clienteId, produtoId e uma quantidade maior que zero"
            );
        }
    }
}
