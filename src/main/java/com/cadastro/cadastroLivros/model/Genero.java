package com.cadastro.cadastroLivros.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


import java.util.List;

@Data
@Entity
@Table(name="generos")
public class Genero {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O genero não pode estar em branco")
    @Column(name="nome" ,length = 50, nullable = false, unique = true)
    private String genero;

    @OneToMany(mappedBy = "genero",  fetch = FetchType.LAZY)
    private List<Livro> livros;

}
