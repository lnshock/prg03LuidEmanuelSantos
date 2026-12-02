/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  luids
 * Created: 2 de dez. de 2026
 */
-- Adiciona a coluna quantidade para alinhar a tabela livro à entidade JPA
ALTER TABLE livro
ADD COLUMN quantidade INTEGER NOT NULL DEFAULT 0;
