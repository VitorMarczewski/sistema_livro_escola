package com.cadastro.cadastroLivros.data.dto.pagina;

import com.cadastro.cadastroLivros.data.dto.livro.LivroRespostaDTO;

import java.util.List;

public record PaginaDTO(
        List<LivroRespostaDTO> livros,
        int pagina,
        int totalPaginas,
        long totalElementos,
        boolean ultimaPagina
) {
}
