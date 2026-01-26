--liquibase formatted sql
--changeset Andr33w:itk-project-jdbc-003
--logicalFilePath:1.0/insert-books.sql

INSERT INTO books
VALUES
('c908fe16-7629-4b61-8469-440a182fe1cd', 'Книга 1', 'Автор 1', '2000'),
('c908fe16-7629-4b61-8469-440a182fe1cb', 'Книга 2', 'Автор 2', '2001'),
('c908fe16-7629-4b61-8469-440a182fe1ca', 'Книга 3', 'Автор 3', '2002');