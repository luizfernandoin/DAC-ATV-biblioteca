package com.biblioteca.sistemacadastrolivros.infrastructure.repository;


import com.biblioteca.sistemacadastrolivros.domain.model.Livro;
import com.biblioteca.sistemacadastrolivros.domain.repository.LivroRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
interface LivroJpaRepository extends JpaRepository<Livro, Long> {
    Optional<Livro> findByIsbn(String isbn);
    boolean existsByIsbn(String isbn);

    @Query("SELECT CASE WHEN COUNT(l) > 0 THEN true ELSE false END FROM Livro l WHERE l.isbn = :isbn AND l.id != :id")
    boolean existsByIsbnAndIdNot(@Param("isbn") String isbn, @Param("id") Long id);
}

@Repository
public class LivroRepositoryImpl implements LivroRepository {
    private final LivroJpaRepository livroJpaRepository;

    public LivroRepositoryImpl(LivroJpaRepository livroJpaRepository) {
        this.livroJpaRepository = livroJpaRepository;
    }

    @Override
    public Livro salvar(Livro livro) {
        return livroJpaRepository.save(livro);
    }

    @Override
    public Optional<Livro> buscarPorId(Long id) {
        return livroJpaRepository.findById(id);
    }

    @Override
    public Optional<Livro> buscarPorIsbn(String isbn) {
        return livroJpaRepository.findByIsbn(isbn);
    }

    @Override
    public List<Livro> listarTodos() {
        return livroJpaRepository.findAll();
    }

    @Override
    public void deletar(Long id) {
        livroJpaRepository.deleteById(id);
    }

    @Override
    public boolean existePorIsbn(String isbn) {
        return livroJpaRepository.existsByIsbn(isbn);
    }

    @Override
    public boolean existePorIsbnEIdDiferente(String isbn, Long id) {
        return livroJpaRepository.existsByIsbnAndIdNot(isbn, id);
    }
}
