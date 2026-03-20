INSERT INTO autores (nome, sobrenome) VALUES
('Machado', 'de Assis'),
('George', 'Orwell'),
('Clarice', 'Lispector');

INSERT INTO generos (nome) VALUES
('Romance'),
('Ficção'),
('Drama');

INSERT INTO livros (titulo, isbn, quantidade_total, quantidade_disponivel, data_lancamento, ativo, autor_id, genero_id) VALUES
('Dom Casmurro', '111', 5, 5, '1899-01-01', true, 1, 1),
('1984', '222', 3, 3, '1949-01-01', true, 2, 2),
('A Hora da Estrela', '333', 4, 4, '1977-01-01', true, 3, 3);
