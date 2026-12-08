-- V14: alinha o nome da coluna com o @Column(name = "valor_total_da_venda") da entidade Venda.
-- A V6 criou a coluna como valor_total_davenda (nome derivado do atributo valorTotalDavenda).
-- RENAME preserva os dados ja gravados.

ALTER TABLE venda RENAME COLUMN valor_total_davenda TO valor_total_da_venda;
