package com.cadastro.cadastroLivros.model;



import jakarta.persistence.*;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


import java.time.LocalDate;



@Entity
@Data
@Table(name = "livros")
public class Livro {
    public Livro(){}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(length = 100, nullable = false)
    private String titulo;


    @Column(length = 100, nullable = false, unique = true)
    private String isbn;



    @Column(nullable = false)
    private Integer quantidadeTotal;

    @Column(nullable = false)
    private Integer quantidadeDisponivel;


    @Column(nullable = false)
    private LocalDate dataLancamento;

    @Column(nullable = false)
    private boolean ativo = true;


    @ManyToOne
    @JoinColumn(
            name = "autor_id",
            nullable = false,
            foreignKey = @ForeignKey(name= "fk_livro_autor")
    )
    private Autor autor;

    @ManyToOne
    @JoinColumn(
            name = "genero_id",
            nullable = false,
            foreignKey = @ForeignKey(name= "fk_livro_genero")
    )
    private Genero genero;

}
