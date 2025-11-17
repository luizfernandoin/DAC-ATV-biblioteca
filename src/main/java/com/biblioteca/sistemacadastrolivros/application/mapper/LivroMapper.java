package com.biblioteca.sistemacadastrolivros.application.mapper;

import com.biblioteca.sistemacadastrolivros.api.dto.LivroRequest;
import com.biblioteca.sistemacadastrolivros.api.dto.LivroResponse;
import com.biblioteca.sistemacadastrolivros.domain.model.Livro;
import org.springframework.stereotype.Component;


@Component
public class LivroMapper {
    public Livro toEntity(LivroRequest request) {
        return new Livro(
                request.getTitulo(),
                request.getAutor(),
                request.getIsbn(),
                request.getAnoPublicacao(),
                request.getQuantidadeEstoque()
        );
    }

    public LivroResponse toResponse(Livro livro) {
        return new LivroResponse(
                livro.getId(),
                livro.getTitulo(),
                livro.getAutor(),
                livro.getIsbn(),
                livro.getAnoPublicacao(),
                livro.getQuantidadeEstoque(),
                livro.getDataCriacao(),
                livro.getDataAtualizacao()
        );
    }
}
