package br.com.mostruario.mostruario_perfumes.config;

import br.com.mostruario.mostruario_perfumes.model.Produtos;
import br.com.mostruario.mostruario_perfumes.model.enums.Categoria;
import br.com.mostruario.mostruario_perfumes.repository.ProdutosRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class RunnerProdutos extends Produtos implements CommandLineRunner {

    private final ProdutosRepository produtosRepository;

    public RunnerProdutos(ProdutosRepository produtosRepository) {
        this.produtosRepository = produtosRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Produtos produto1 = Produtos.builder().nome("Royal").marca("Eudora").preco(new BigDecimal("199.90")).descricao("Perfume masculino importado").disponivel(true).categoria(Categoria.PERFUME).fotoUrl("/img/fotoproduto1.jpeg").destaque(true).build();
        Produtos produto2 = Produtos.builder().nome("Ameerati").marca("Al Wataniah").preco(new BigDecimal("190.99")).descricao("Perfume masculino importado").disponivel(true).categoria(Categoria.PERFUME).fotoUrl("/img/fotoproduto2.jpeg").destaque(true).build();
        Produtos produto3 = Produtos.builder().nome("Attar Al Wesal").marca("Al Wataniah").preco(new BigDecimal("179.90")).descricao("Perfume masculino importado").disponivel(true).categoria(Categoria.PERFUME).fotoUrl("/img/fotoproduto3.jpeg").destaque(false).build();
        List<Produtos> produtos = new ArrayList<>();
        produtos.add(produto1);
        produtos.add(produto2);
        produtos.add(produto3);
        produtosRepository.saveAll(produtos);
    }
}
