package com.cadastro.cadastroLivros.specification;

import com.cadastro.cadastroLivros.model.Livro;
import org.springframework.data.jpa.domain.Specification;

public class LivroSpecs {
    public static Specification<Livro> temTitulo(String titulo) {
        return (root, query, cb)
                -> (titulo == null || titulo.isBlank()) ? null
                : cb.like(cb.lower(root.get("titulo")), "%" + titulo.toLowerCase() + "%");
    }

    public static Specification<Livro> temAutor(String autor) {
        return (root, query, cb)
                -> (autor == null || autor.isBlank()) ? null
                : cb.like(cb.concat(cb.lower(root.get("autor").get("nome")), cb.lower(root.get("autor").get("sobrenome"))), "%" + autor.toLowerCase() + "%");
    }

    public static Specification<Livro> temGenero(String genero) {
        return ((root, query, cb)
                -> (genero == null || genero.isBlank()) ? null
                : cb.like(cb.lower(root.get("genero").get("genero")), "%" + genero.toLowerCase() + "%"));
    }

    public static Specification<Livro> estaDisponivel(Boolean estaDisponivel) {
        return ((root, query, cb)
                -> (estaDisponivel == null) ? null :
                cb.equal(root.get("ativo"), estaDisponivel));
    }
}
