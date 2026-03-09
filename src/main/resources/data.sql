-- Table modeleVoiture
INSERT INTO modeleVoiture (marqueVoiture, modeleVoiture) VALUES
                                                             ('KIA', 'SPORTAGE'),
                                                             ('HYUNDAI', 'GETZ'),
                                                             ('DAEWOO', 'LACETTI'),
                                                             ('FORD', 'RANGER'),
                                                             ('GMC', 'YUKON');

-- Table pieceAuto
INSERT INTO pieceAuto (id_modele_voiture, serialNumber, price) VALUES
                                                                   (1, 'SN-KIA-001', 250.00),
                                                                   (2, 'SN-HYU-002', 180.50),
                                                                   (3, 'SN-DAE-003', 210.75),
                                                                   (4, 'SN-FOR-004', 320.00),
                                                                   (5, 'SN-GMC-005', 450.99);

-- Table vente
INSERT INTO vente (id_piece_auto, quantity, date) VALUES
                                                      (1, 2, '2026-01-10 10:30:00'),
                                                      (2, 1, '2026-01-12 14:20:00'),
                                                      (3, 3, '2026-01-15 09:10:00'),
                                                      (4, 1, '2026-01-18 16:45:00'),
                                                      (5, 4, '2026-01-20 11:00:00');

-- Table mechanic
INSERT INTO mechanic (name, marqueVoiture) VALUES
                                               ('Jean Rakoto', 'KIA'),
                                               ('Paul Randria', 'HYUNDAI'),
                                               ('Marie Rasoanaivo', 'DAEWOO'),
                                               ('Luc Andrian', 'FORD'),
                                               ('David Razafy', 'GMC');

-- Table reparation
INSERT INTO reparation (id_mechanic, id_modele_voiture, cost) VALUES
                                                                  (1, 1, 120.00),
                                                                  (2, 2, 95.50),
                                                                  (3, 3, 110.00),
                                                                  (4, 4, 150.75),
                                                                  (5, 5, 200.00);
