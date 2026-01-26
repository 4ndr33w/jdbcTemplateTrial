--liquibase formatted sql
--changeset Andr33w:itk-project-jdbc-002
--logicalFilePath:1.0/books.sql

CREATE TABLE IF NOT EXISTS books (
    id                  UUID            PRIMARY KEY DEFAULT uuid_generate_v4(),
    title               TEXT            NOT NULL,
    author              TEXT            NOT NULL,
    publication_year    TEXT            NOT NULL
);

--rollback DROP TABLE IF EXISTS books;