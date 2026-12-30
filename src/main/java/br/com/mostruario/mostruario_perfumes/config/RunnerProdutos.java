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
        Produtos produto3 = Produtos.builder().nome("Attar Al Wesal").marca("Al Wataniah").preco(new BigDecimal("179.90")).descricao("Perfume masculino importado").disponivel(false).categoria(Categoria.PERFUME).fotoUrl("/img/fotoproduto3.jpeg").destaque(true).build();
        Produtos produto4 = Produtos.builder().nome("produto teste numero 4").marca("Apple").preco(new BigDecimal("88.90")).descricao("teste de categoria").disponivel(false).categoria(Categoria.RELOGIO).fotoUrl("/img/imagem-teste-4.jpeg").destaque(true).build();
        Produtos produto5 = Produtos.builder().nome("produto teste numero 5").marca("Romaneo").preco(new BigDecimal("290.90")).descricao("teste de categoria 2").disponivel(true).categoria(Categoria.ACESSORIO).fotoUrl("/img/imagem-teste-5.jpeg").destaque(true).build();
        Produtos produto6 = Produtos.builder().nome("produto teste numero 6").marca("Romaneo").preco(new BigDecimal("96.90")).descricao("teste de categoria 3").disponivel(true).categoria(Categoria.ACESSORIO).fotoUrl("/img/imagem-teste-6.jpeg").destaque(true).build();
        Produtos produto7 = Produtos.builder().nome("produto teste numero 7").marca("Importado?").preco(new BigDecimal("478.90")).descricao("teste de categoria 4").disponivel(true).categoria(Categoria.PERFUME).fotoUrl("/img/imagem-teste-7.jpeg").destaque(false).build();


        List<Produtos> produtos = new ArrayList<>();
        produtos.add(produto1);
        produtos.add(produto2);
        produtos.add(produto3);
        produtos.add(produto4);
        produtos.add(produto5);
        produtos.add(produto6);
        produtos.add(produto7);
        produtosRepository.saveAll(produtos);
    }
}
