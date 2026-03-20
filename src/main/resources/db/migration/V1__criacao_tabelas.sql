CREATE TABLE autores (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    sobrenome VARCHAR(50) NOT NULL
);

CREATE TABLE generos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE livros (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    isbn VARCHAR(100) NOT NULL UNIQUE,
    quantidade_total INT NOT NULL,
    quantidade_disponivel INT NOT NULL,
    data_lancamento DATE NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    autor_id BIGINT NOT NULL,
    genero_id BIGINT NOT NULL,
    CONSTRAINT fk_livro_autor FOREIGN KEY (autor_id) REFERENCES autores(id),
    CONSTRAINT fk_livro_genero FOREIGN KEY (genero_id) REFERENCES generos(id)
);
