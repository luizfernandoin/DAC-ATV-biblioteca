package com.biblioteca.sistemacadastrolivros.application.service;

import com.biblioteca.sistemacadastrolivros.domain.model.Livro;
import com.biblioteca.sistemacadastrolivros.domain.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Transactional
public class LivroService {
    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public Livro cadastrar(Livro livro) {
        validarAnoPublicacaoRealista(livro.getAnoPublicacao());

        if (livroRepository.existePorIsbn(livro.getIsbn())) {
            throw new IllegalArgumentException("Já existe um livro cadastrado com este ISBN: " + livro.getIsbn());
        }

        return livroRepository.salvar(livro);
    }

    public List<Livro> listarTodos() {
        return livroRepository.listarTodos();
    }

    public Livro buscarPorId(Long id) {
        return livroRepository.buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado com ID: " + id));
    }

    public Livro buscarPorIsbn(String isbn) {
        return livroRepository.buscarPorIsbn(isbn)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado com ISBN: " + isbn));
    }

    public Livro atualizar(Long id, Livro livroAtualizado) {
        Livro livroExistente = livroRepository.buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado com ID: " + id));

        validarAnoPublicacaoRealista(livroAtualizado.getAnoPublicacao());

        if (livroRepository.existePorIsbnEIdDiferente(livroAtualizado.getIsbn(), id)) {
            throw new IllegalArgumentException("Já existe outro livro cadastrado com este ISBN: " + livroAtualizado.getIsbn());
        }

        livroExistente.setTitulo(livroAtualizado.getTitulo());
        livroExistente.setAutor(livroAtualizado.getAutor());
        livroExistente.setIsbn(livroAtualizado.getIsbn());
        livroExistente.setAnoPublicacao(livroAtualizado.getAnoPublicacao());
        livroExistente.setQuantidadeEstoque(livroAtualizado.getQuantidadeEstoque());

        return livroRepository.salvar(livroExistente);
    }

    public void deletar(Long id) {
        if (!livroRepository.buscarPorId(id).isPresent()) {
            throw new EntityNotFoundException("Livro não encontrado com ID: " + id);
        }
        livroRepository.deletar(id);
    }

    private void validarAnoPublicacaoRealista(Integer ano) {
        int anoAtual = java.time.Year.now().getValue();
        if (ano > anoAtual + 1) {
            throw new IllegalArgumentException("Ano de publicação não pode ser no futuro distante: " + ano);
        }
    }
}
