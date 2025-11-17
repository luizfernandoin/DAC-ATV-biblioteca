package com.biblioteca.sistemacadastrolivros.application.service;


import com.biblioteca.sistemacadastrolivros.domain.model.Livro;
import com.biblioteca.sistemacadastrolivros.domain.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class LivroServiceTest {

    @Mock
    private LivroRepository livroRepository;

    @InjectMocks
    private LivroService livroService;

    private Livro livro;

    @BeforeEach
    void setUp() {
        livro = new Livro("Dom Casmurro", "Machado de Assis", "978-85-123-4567-8", 1899, 5);
        livro.setId(1L);
    }

    @Test
    void deveCadastrarLivroComSucesso() {
        // Arrange
        when(livroRepository.existePorIsbn("978-85-123-4567-8")).thenReturn(false);
        when(livroRepository.salvar(any(Livro.class))).thenReturn(livro);

        // Act
        Livro resultado = livroService.cadastrar(livro);

        // Assert
        assertNotNull(resultado);
        assertEquals("Dom Casmurro", resultado.getTitulo());
        verify(livroRepository).existePorIsbn("978-85-123-4567-8");
        verify(livroRepository).salvar(any(Livro.class));
    }

    @Test
    void deveLancarExcecaoQuandoCadastrarLivroComISBNDuplicado() {
        // Arrange
        when(livroRepository.existePorIsbn("978-85-123-4567-8")).thenReturn(true);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> livroService.cadastrar(livro));

        assertEquals("Já existe um livro cadastrado com este ISBN: 978-85-123-4567-8", exception.getMessage());
        verify(livroRepository, never()).salvar(any(Livro.class));
    }

    @Test
    void deveListarTodosOsLivros() {
        // Arrange
        when(livroRepository.listarTodos()).thenReturn(List.of(livro));

        // Act
        List<Livro> resultado = livroService.listarTodos();

        // Assert
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(livroRepository).listarTodos();
    }

    @Test
    void deveBuscarLivroPorId() {
        // Arrange
        when(livroRepository.buscarPorId(1L)).thenReturn(Optional.of(livro));

        // Act
        Livro resultado = livroService.buscarPorId(1L);

        // Assert
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        verify(livroRepository).buscarPorId(1L);
    }

    @Test
    void deveLancarExcecaoQuandoBuscarPorIdNaoEncontrado() {
        // Arrange
        when(livroRepository.buscarPorId(1L)).thenReturn(Optional.empty());

        // Act & Assert
        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class,
                () -> livroService.buscarPorId(1L));

        assertEquals("Livro não encontrado com ID: 1", exception.getMessage());
    }

    @Test
    void deveAtualizarLivroComSucesso() {
        // Arrange
        Livro livroAtualizado = new Livro("Dom Casmurro - Edição Especial", "Machado de Assis",
                "978-85-123-4567-8", 1899, 10);

        when(livroRepository.buscarPorId(1L)).thenReturn(Optional.of(livro));
        when(livroRepository.existePorIsbnEIdDiferente("978-85-123-4567-8", 1L)).thenReturn(false);
        when(livroRepository.salvar(any(Livro.class))).thenReturn(livroAtualizado);

        // Act
        Livro resultado = livroService.atualizar(1L, livroAtualizado);

        // Assert
        assertNotNull(resultado);
        assertEquals("Dom Casmurro - Edição Especial", resultado.getTitulo());
        verify(livroRepository).buscarPorId(1L);
        verify(livroRepository).existePorIsbnEIdDiferente("978-85-123-4567-8", 1L);
        verify(livroRepository).salvar(any(Livro.class));
    }

    @Test
    void deveDeletarLivroComSucesso() {
        // Arrange
        when(livroRepository.buscarPorId(1L)).thenReturn(Optional.of(livro));

        // Act
        livroService.deletar(1L);

        // Assert
        verify(livroRepository).buscarPorId(1L);
        verify(livroRepository).deletar(1L);
    }

    @Test
    void deveLancarExcecaoQuandoDeletarLivroNaoEncontrado() {
        // Arrange
        when(livroRepository.buscarPorId(1L)).thenReturn(Optional.empty());

        // Act & Assert
        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class,
                () -> livroService.deletar(1L));

        assertEquals("Livro não encontrado com ID: 1", exception.getMessage());
        verify(livroRepository, never()).deletar(1L);
    }

    @Test
    void deveValidarAnoPublicacaoNoFuturoDistante() {
        // Arrange
        Livro livroFuturo = new Livro("Livro do Futuro", "Autor", "123", 3000, 5);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> livroService.cadastrar(livroFuturo));

        assertTrue(exception.getMessage().contains("Ano de publicação não pode ser no futuro distante"));
    }
}
