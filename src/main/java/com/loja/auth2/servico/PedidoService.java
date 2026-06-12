package com.loja.auth2.servico; 
  
import com.loja.auth2.dto.CheckoutDTO; 
import com.loja.auth2.entidade.*; 
import com.loja.auth2.excecao.RegraNegocioException; 
import com.loja.auth2.repositorio.*; 
import org.springframework.stereotype.Service; 
import org.springframework.transaction.annotation.Transactional; 
  
import java.math.BigDecimal; 
import java.util.List; 
  
@Service 
public class PedidoService { 
  
    private final CarrinhoItemRepository carrinhoRepo; 
    private final PedidoRepository pedidoRepo; 
    private final ProdutoRepository produtoRepo; 
  
    public PedidoService(CarrinhoItemRepository carrinhoRepo, 
                         PedidoRepository pedidoRepo, 
                         ProdutoRepository produtoRepo) { 
        this.carrinhoRepo = carrinhoRepo; 
        this.pedidoRepo = pedidoRepo; 
        this.produtoRepo = produtoRepo; 
    } 
  
    @Transactional 
    public Pedido fazerCheckout(Usuario usuario, CheckoutDTO dto) { 
        List<CarrinhoItem> itens = carrinhoRepo.findByUsuarioId(usuario.getId()); 
        if (itens.isEmpty()) { 
            throw new RegraNegocioException("Carrinho vazio."); 
        } 
  
        Pedido pedido = Pedido.builder() 
            .usuario(usuario) 
            .enderecoEntrega(dto.enderecoEntrega()) 
            .total(BigDecimal.ZERO) 
            .build(); 
  
        BigDecimal total = BigDecimal.ZERO; 
  
        for (CarrinhoItem ci : itens) { 
            Produto p = ci.getProduto(); 
            if (!p.getAtivo()) { 
                throw new RegraNegocioException("Produto inativo: " + p.getNome()); 
            } 
            if (p.getEstoque() < ci.getQuantidade()) { 
                throw new RegraNegocioException( 
                    "Estoque insuficiente para " + p.getNome() + 
                    " (disponível: " + p.getEstoque() + ")"); 
            } 
            // Decrementa estoque 
            p.setEstoque(p.getEstoque() - ci.getQuantidade()); 
  
            // Snapshot no item do pedido 
            ItemPedido item = ItemPedido.builder() 
                .pedido(pedido) 
                .produto(p) 
                .nomeProduto(p.getNome()) 
                .precoUnitario(p.getPreco()) 
                .quantidade(ci.getQuantidade()) 
                .build(); 
  
            pedido.getItens().add(item); 
            total = total.add(item.getSubtotal()); 
        } 
  
        pedido.setTotal(total); 
        pedido = pedidoRepo.save(pedido); 
  
        carrinhoRepo.deleteByUsuarioId(usuario.getId()); 
        return pedido; 
    } 
}