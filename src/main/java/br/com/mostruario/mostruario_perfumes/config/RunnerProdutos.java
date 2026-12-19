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
            Produtos produto1 = Produtos.builder().nome("Celebre").marca("oBoticario").preco(new BigDecimal("139.90")).descricao("Perfume masculino").disponivel(true).categoria(Categoria.PERFUME).fotoUrl("/img/imagem1teste.jpeg").build();
        Produtos produto2 = Produtos.builder().nome("Homem").marca("Natura").preco(new BigDecimal("147.90")).descricao("Perfume masculino").disponivel(true).categoria(Categoria.PERFUME).fotoUrl("/img/fotoproduto2.jpeg").build();
        Produtos produto3 = Produtos.builder().nome("SmartWatch").marca("Aple").preco(new BigDecimal("199.90")).descricao("Relogio inteligente").disponivel(true).categoria(Categoria.RELOGIO).fotoUrl("/img/fotoproduto3.jpeg").build();
        Produtos produto4 = Produtos.builder().nome("Fone de ouvido").marca("Sansung").preco(new BigDecimal("89.90")).descricao("Fone auricular").disponivel(true).categoria(Categoria.ACESSORIO).fotoUrl("/img/produto4.jpeg").build();
        List<Produtos> produtos = new ArrayList<>();
        produtos.add(produto1);
        produtos.add(produto2);
        produtos.add(produto3);
        produtos.add(produto4);
        produtosRepository.saveAll(produtos);
    }
}
