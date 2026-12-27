package br.com.mostruario.mostruario_perfumes.repository;

import br.com.mostruario.mostruario_perfumes.model.enums.Categoria;
import br.com.mostruario.mostruario_perfumes.model.Produtos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

    @Query("SELECT p FROM Produtos p WHERE (:categoria IS NULL OR p.categoria = :categoria) AND " +
            "(:nome IS NULL OR LOWER(p.nome) LIKE LOWER(CONCAT('%', :nome, '%'))) AND " +
            "(:disponivel IS NULL OR p.disponivel = :disponivel) AND " +
            "(:marca IS NULL OR LOWER(p.marca) LIKE LOWER(CONCAT('%', :marca, '%'))) AND " +
            "(:destaque IS NULL OR p.destaque = :destaque)")
    List<Produtos> listarProdutos(@Param("categoria") Categoria categoria,  @Param("nome") String nome, @Param("disponivel")  Boolean disponivel, @Param("marca") String marca, @Param("destaque") Boolean destaque);

    }