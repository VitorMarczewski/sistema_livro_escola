package com.cadastro.cadastroLivros.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(
        name = "autores",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"nome", "sobrenome"}
        )
)
public class Autor {
    public Autor() {};

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private long id;

    @NotBlank(message = "O nome não pode estar em branco")
    @Column(length = 50, nullable = false)
    private String nome;

    @NotBlank(message = "O sobrenome não pode estar em branco")
    @Column(length = 50, nullable = false)
    private String sobrenome;

    @OneToMany(mappedBy = "autor", fetch = FetchType.LAZY)
    private List<Livro> livros;

}
