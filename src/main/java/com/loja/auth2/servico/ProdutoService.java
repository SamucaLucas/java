package com.loja.auth2.servico; 
  
import com.loja.auth2.dto.*; 
import com.loja.auth2.entidade.*; 
import com.loja.auth2.excecao.RecursoNaoEncontradoException; 
import com.loja.auth2.repositorio.*; 
import org.springframework.data.domain.Page; 
import org.springframework.data.domain.Pageable; 
import org.springframework.stereotype.Service; 
import org.springframework.transaction.annotation.Transactional; 
  
@Service 
public class ProdutoService { 
  
    private final ProdutoRepository produtoRepo; 
    private final CategoriaRepository categoriaRepo; 
  
    public ProdutoService(ProdutoRepository produtoRepo, CategoriaRepository 
categoriaRepo) { 
        this.produtoRepo = produtoRepo; 
        this.categoriaRepo = categoriaRepo; 
    } 
  
    public Page<ProdutoDTO> listar(String termo, String categoriaSlug, Pageable 
pageable) { 
        return produtoRepo.buscar( 
            (termo == null || termo.isBlank()) ? null : termo, 
            (categoriaSlug == null || categoriaSlug.isBlank()) ? null : categoriaSlug, 
            pageable 
        ).map(this::toDTO); 
    } 
  
    public ProdutoDTO buscarPorId(Long id) { 
        Produto p = produtoRepo.findById(id) 
            .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado")); 
        return toDTO(p); 
    } 
  
    @Transactional 
    public ProdutoDTO criar(ProdutoRequestDTO dto) { 
        Categoria cat = categoriaRepo.findById(dto.categoriaId()) 
            .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada")); 
        Produto p = Produto.builder() 
            .nome(dto.nome()) 
            .descricao(dto.descricao()) 
            .preco(dto.preco()) 
            .estoque(dto.estoque()) 
            .imagemUrl(dto.imagemUrl()) 
            .categoria(cat) 
            .ativo(true) 
            .build(); 
        return toDTO(produtoRepo.save(p)); 
    } 
  
    @Transactional 
    public ProdutoDTO atualizar(Long id, ProdutoRequestDTO dto) { 
        Produto p = produtoRepo.findById(id) 
            .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado")); 
        Categoria cat = categoriaRepo.findById(dto.categoriaId()) 
            .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada")); 
        p.setNome(dto.nome()); 
        p.setDescricao(dto.descricao()); 
        p.setPreco(dto.preco()); 
        p.setEstoque(dto.estoque()); 
        p.setImagemUrl(dto.imagemUrl()); 
        p.setCategoria(cat); 
        return toDTO(p); 
    } 
  
    @Transactional 
    public void inativar(Long id) { 
        Produto p = produtoRepo.findById(id) 
            .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado")); 
        p.setAtivo(false); 
    } 
  
    private ProdutoDTO toDTO(Produto p) { 
        return new ProdutoDTO(p.getId(), p.getNome(), p.getDescricao(), 
            p.getPreco(), p.getEstoque(), p.getImagemUrl(), 
            p.getCategoria().getId(), p.getCategoria().getNome(), p.getAtivo()); 
    } 
}