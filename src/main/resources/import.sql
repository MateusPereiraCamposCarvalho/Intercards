-- Modalidades
INSERT INTO tb_modalidade (id, descricao, limite_jogadores) VALUES (1, 'Futsal', 5);
INSERT INTO tb_modalidade (id, descricao, limite_jogadores) VALUES (2, 'Voleibol', 6);
INSERT INTO tb_modalidade (id, descricao, limite_jogadores) VALUES (3, 'Basquetebol', 5);

-- Equipes
INSERT INTO tb_equipe (id, nome, modalidade_id) VALUES (1, 'Tigres', 1);
INSERT INTO tb_equipe (id, nome, modalidade_id) VALUES (2, 'Aguias', 2);
INSERT INTO tb_equipe (id, nome, modalidade_id) VALUES (3, 'Leoes', 3);

-- Jogadores
INSERT INTO tb_jogador (id, nome, numero, equipe_id) VALUES (1, 'Joao', 10, 1);
INSERT INTO tb_jogador (id, nome, numero, equipe_id) VALUES (2, 'Pedro', 7, 1);
INSERT INTO tb_jogador (id, nome, numero, equipe_id) VALUES (3, 'Lucas', 9, 2);
