package com.biblioteca.sistemacadastrolivros.api.dto;

import java.time.LocalDateTime;

public class LivroResponse {
    private Long id;
    private String titulo;
    private String autor;
    private String isbn;
    private Integer anoPublicacao;
    private Integer quantidadeEstoque;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;

    public LivroResponse(Long id, String titulo, String autor, String isbn,
                         Integer anoPublicacao, Integer quantidadeEstoque,
                         LocalDateTime dataCriacao, LocalDateTime dataAtualizacao) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.quantidadeEstoque = quantidadeEstoque;
        this.dataCriacao = dataCriacao;
        this.dataAtualizacao = dataAtualizacao;
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public Integer getAnoPublicacao() { return anoPublicacao; }
    public Integer getQuantidadeEstoque() { return quantidadeEstoque; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
}
