/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  luids
 * Created: 2 de dez. de 2026
 */
-- Garante que não existam dois livros com o mesmo ISBN
ALTER TABLE livro
ADD CONSTRAINT uk_livro_isbn UNIQUE (isbn);
