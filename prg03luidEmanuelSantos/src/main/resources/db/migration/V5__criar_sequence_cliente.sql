/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  luids
 * Created: 2 de dez. de 2026
 */
-- Cria cliente_SEQ para a Task 05 (reconstrucao limpa pelo Flyway) 
CREATE SEQUENCE IF NOT EXISTS cliente_SEQ
    INCREMENT BY 50
    START WITH 1
    OWNED BY NONE;
