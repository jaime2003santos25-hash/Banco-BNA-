-- =====================================================
-- PROJETO: SISTEMA BANCÁRIO
-- BANCO DE DADOS: escola_bancaria
-- =====================================================

-- ETAPA 1: Criar o banco de dados.
-- Execute conectado ao banco postgres:
CREATE DATABASE escola_bancaria;

-- ETAPA 2: Conecte-se ao banco escola_bancaria
-- antes de executar os comandos abaixo.

CREATE TABLE contas (
    id BIGSERIAL PRIMARY KEY,
    titular VARCHAR(100) NOT NULL,
    numero VARCHAR(20) NOT NULL UNIQUE,
    saldo NUMERIC(12, 2) NOT NULL,
    CONSTRAINT chk_saldo_nao_negativo CHECK (saldo >= 0)
);

-- Dados iniciais do trabalho.
INSERT INTO contas (titular, numero, saldo) VALUES
('Aldenice', '1001', 500.00),
('Marina', '1002', 200.00),
('Jayme', '1003', 800.00);

-- Consulta para conferência.
SELECT id, titular, numero, saldo
FROM contas
ORDER BY numero;