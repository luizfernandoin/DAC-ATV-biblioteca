# 📚 Sistema de Cadastro de Livros - Biblioteca Municipal

<div align="center">
  <img alt="Version" src="https://img.shields.io/badge/version-1.0.0-blue.svg?cacheSeconds=2592000" />
  <img alt="Java" src="https://img.shields.io/badge/Java-21-red" />
  <img alt="Spring Boot" src="https://img.shields.io/badge/Spring%20Boot-3.5.7-brightgreen" />
</div>

## Table of Contents
- [Descrição](#descrição)
- [Funcionalidades](#funcionalidades)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Arquitetura](#arquitetura)
- [Como Executar](#como-executar)
- [Desenvolvedor](#desenvolvedor)

## Descrição
Sistema CRUD para gerenciamento do acervo de livros da Biblioteca Municipal, desenvolvido com Spring Boot seguindo arquitetura em 4 camadas. O projeto atende todos os requisitos de cadastro, consulta, atualização e remoção de livros com validações de negócio.

## Funcionalidades
- **Cadastro de Livros:** Registro completo com validação de ISBN único
- **Consulta Flexível:** Busca por ID, ISBN ou listagem completa
- **Atualização Segura:** Edição com preservação de integridade dos dados
- **Exclusão Validada:** Remoção com verificação de existência prévia
- **Validações Robustas:** Regras de negócio para ano de publicação e estoque

## Tecnologias Utilizadas
### Backend:
- Java with Spring Boot
- Java 21 com Spring Boot 3.5.7
- Spring Data JPA para persistência
- H2 Database (banco em memória)
- Spring Validation para validações
- Maven para gerenciamento de dependências

### Testes
- JUnit 5 para testes unitários
- Mockito para mocking de dependências
- Lombok para redução de boilerplate

## Endpoints da API
| Método | URL                       | Descrição                  |
|--------|---------------------------|----------------------------|
| POST   | `/api/livros`             | Cadastrar novo livro       |
| GET    | `/api/livros`             | Listar todos os livros     |
| GET    | `/api/livros/{id}`        | Buscar livro por ID        |
| GET    | `/api/livros/isbn/{isbn}` | Buscar livro por ISBN      |
| PUT    | `/api/livros/{id}`        | Atualizar livro existente  |
| DELETE | `/api/livros/{id}`        | Remover livro do catálogo  |

## Arquitetura
```text
📦 sistema-cadastro-livros
└── 📁 src/main/java/com/biblioteca/
    ├── 📁 interface/           # Camada de API (Controllers)
    ├── 📁 application/         # Serviços e DTOs
    ├── 📁 domain/              # Regras de negócio e modelos
    └── 📁 infrastructure/      # Repositórios e configurações
```

## Como Executar
### 📋 Pré-requisitos
- Java 21+
- Maven 3.6+
- Git

### 1. Clonar e Configurar

```bash
# Clonar repositório
git clone https://github.com/luizfernandoin/DAC-ATV-biblioteca.git
cd sistema-cadastro-livros
```

### 2. Executar Aplicação
```bash
# Opção 1: Executar diretamente
mvn spring-boot:run

# Opção 2: Compilar e executar
mvn clean package
java -jar target/sistema-cadastro-livros-0.0.1-SNAPSHOT.jar
```

### 3. Acessar Aplicação
| Recurso | URL                               |
|--------|-----------------------------------|
| API REST   | http://localhost:8080/api/livros  |
| H2 Console    | 	http://localhost:8080/h2-console |

### 4. Executar Testes
```bash
# Executar todos os testes
mvn test

# Executar com relatório
mvn test surefire-report:report
```

## Desenvolvedor

<table>
  <tbody>
    <tr>
      <td align="center" valign="top" width="25%">
        <a href="https://github.com/luizfernandoin">
          <img src="https://avatars.githubusercontent.com/u/106038535?v=4?s=60" width="60px;" alt="Luiz"/>
          <br />
          <sub><b>Luiz Fernando</b></sub>
        </a>
        <br />
        <a href="https://github.com/luizfernandoin/AgroConnect/commits?author=luizfernandoin" title="Backend">💻</a>
      </td>
    </tr>
  </tbody>
</table>
