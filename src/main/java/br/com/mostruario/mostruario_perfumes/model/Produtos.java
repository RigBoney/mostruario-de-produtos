package br.com.mostruario.mostruario_perfumes.model;

import java.math.BigDecimal;


import br.com.mostruario.mostruario_perfumes.model.enums.Categoria;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Produtos {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String nome;
    @NotBlank
    private String marca;
    @NotNull
    @Positive
    private BigDecimal preco;
    @NotBlank
    private String descricao;
    private boolean disponivel;
    @Enumerated(EnumType.STRING)
    @NotNull
    private Categoria categoria;
    private String fotoUrl;
    private Boolean destaque;

}
