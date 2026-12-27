package br.com.mostruario.mostruario_perfumes.controller;

import br.com.mostruario.mostruario_perfumes.model.enums.Categoria;
import br.com.mostruario.mostruario_perfumes.model.Produtos;
import br.com.mostruario.mostruario_perfumes.repository.ProdutosRepository;
import jakarta.validation.Valid;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutosController {

    private final ProdutosRepository produtosRepository;

    public ProdutosController(ProdutosRepository produtosRepository) {
        this.produtosRepository = produtosRepository;
    }

    @GetMapping
    public List<Produtos> findAll(@RequestParam(required = false) Categoria categoria,
                                  @RequestParam(required = false) String nome,
                                  @RequestParam(required = false) Boolean disponivel,
                                  @RequestParam(required = false) String marca,
                                  @RequestParam(required = false) Boolean destaque){
        return produtosRepository.listarProdutos(categoria, nome, disponivel, marca, destaque);
    }

    @PostMapping
    public Produtos save(@Valid @RequestBody Produtos produtos) {
        return produtosRepository.save(produtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produtos> findById(@PathVariable Long id) {
        return produtosRepository.findById(id)
                .map(produtos -> ResponseEntity.ok().body(produtos))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produtos> update(@PathVariable Long id, @Valid @RequestBody Produtos p) {
        return produtosRepository.findById(id)
                .map(produtos -> {
                    produtos.setNome(p.getNome());
                    produtos.setMarca(p.getMarca());
                    produtos.setPreco(p.getPreco());
                    produtos.setDescricao(p.getDescricao());
                    produtos.setDisponivel(p.isDisponivel());
                    produtos.setCategoria(p.getCategoria());
                    produtos.setFotoUrl(p.getFotoUrl());
                    produtos.setDestaque(p.getDestaque());
                    produtosRepository.save(produtos);
                    return ResponseEntity.ok().body(produtos);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!produtosRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        produtosRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}