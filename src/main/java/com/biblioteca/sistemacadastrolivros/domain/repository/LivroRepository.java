package com.biblioteca.sistemacadastrolivros.domain.repository;

import com.biblioteca.sistemacadastrolivros.domain.model.Livro;

import java.util.List;
import java.util.Optional;

public interface LivroRepository {
    Livro salvar(Livro livro);
    Optional<Livro> buscarPorId(Long id);
    Optional<Livro> buscarPorIsbn(String isbn);
    List<Livro> listarTodos();
    void deletar(Long id);

    boolean existePorIsbn(String isbn);
    boolean existePorIsbnEIdDiferente(String isbn, Long id);
}
