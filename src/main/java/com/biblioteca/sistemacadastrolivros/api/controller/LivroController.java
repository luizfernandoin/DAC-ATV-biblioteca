package com.biblioteca.sistemacadastrolivros.api.controller;

import com.biblioteca.sistemacadastrolivros.api.dto.LivroRequest;
import com.biblioteca.sistemacadastrolivros.api.dto.LivroResponse;
import com.biblioteca.sistemacadastrolivros.application.mapper.LivroMapper;
import com.biblioteca.sistemacadastrolivros.application.service.LivroService;
import com.biblioteca.sistemacadastrolivros.domain.model.Livro;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/livros")
public class LivroController {

    private final LivroService livroService;
    private final LivroMapper livroMapper;

    public LivroController(LivroService livroService, LivroMapper livroMapper) {
        this.livroService = livroService;
        this.livroMapper = livroMapper;
    }

    @PostMapping
    public ResponseEntity<LivroResponse> cadastrar(@Valid @RequestBody LivroRequest request) {
        Livro livro = livroMapper.toEntity(request);
        Livro livroSalvo = livroService.cadastrar(livro);
        LivroResponse response = livroMapper.toResponse(livroSalvo);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<LivroResponse>> listarTodos() {
        List<Livro> livros = livroService.listarTodos();
        List<LivroResponse> responses = livros.stream()
                .map(livroMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroResponse> buscarPorId(@PathVariable Long id) {
        Livro livro = livroService.buscarPorId(id);
        LivroResponse response = livroMapper.toResponse(livro);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<LivroResponse> buscarPorIsbn(@PathVariable String isbn) {
        Livro livro = livroService.buscarPorIsbn(isbn);
        LivroResponse response = livroMapper.toResponse(livro);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivroResponse> atualizar(@PathVariable Long id,
                                                   @Valid @RequestBody LivroRequest request) {
        Livro livroAtualizado = livroMapper.toEntity(request);
        Livro livro = livroService.atualizar(id, livroAtualizado);
        LivroResponse response = livroMapper.toResponse(livro);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        livroService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}