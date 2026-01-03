

INSERT INTO locals (id, name, parent_id) VALUES (1, 'Almoxarifado', NULL),
                                             (2, 'Cozinha', NULL),
                                             (3, 'Prateleira A', 1),
                                             (4, 'Prateleira B', 1);


INSERT INTO tags (id, name, color) VALUES
                                       (1, 'perecivel', '#FF5733'),
                                       (2, 'limpeza', '#3498DB'),
                                       (3, 'escritorio', '#2ECC71'),
                                       (4, 'eletronico', '#9B59B6');


INSERT INTO items (id, name, description, local_id) VALUES
                                                        (1, 'Papel A4', 'Resma com 500 folhas', 3),
                                                        (2, 'Detergente', 'Detergente neutro 500ml', 2),
                                                        (3, 'Café', 'Café em pó 500g', 2),
                                                        (4, 'Mouse USB', 'Mouse óptico com fio', 1);


INSERT INTO item_has_tags (item_id, tag_id) VALUES
                                                (1, 3), -- Papel A4 -> escritorio
                                                (2, 2), -- Detergente -> limpeza
                                                (3, 1), -- Café -> perecivel
                                                (4, 4), -- Mouse -> eletronico
                                                (4, 3); -- Mouse -> escritorio