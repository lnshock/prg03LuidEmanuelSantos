/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  luids
 * Created: 2 de dez. de 2026
 */
-- Cria a tabela de livros na primeira versão do schema
CREATE TABLE livro(
  id BIGSERIAL PRIMARY KEY, 
  nome VARCHAR(120) NOT NULL,
  isbn VARCHAR(20) NOT NULL,
  escritor VARCHAR(120) NOT NULL,
  valor BIGINT NOT NULL
);

