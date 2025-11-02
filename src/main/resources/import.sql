-- This file allow to write SQL commands that will be emitted in test and dev.
-- The commands are commented as their support depends of the database
-- insert into myentity (id, field) values(1, 'field-1');
-- insert into myentity (id, field) values(2, 'field-2');
-- insert into myentity (id, field) values(3, 'field-3');
-- alter sequence myentity_seq restart with 4;



-- Inserisci alcuni autori
INSERT INTO Autore (id, nome, cognome) VALUES (1, 'Alessandro', 'Manzoni');
INSERT INTO Autore (id, nome, cognome) VALUES (2, 'Dante', 'Alighieri');
INSERT INTO Autore (id, nome, cognome) VALUES (3, 'Italo', 'Calvino');

-- Inserisci alcuni libri
INSERT INTO Libro (id, titolo, editore, autore_id) VALUES (1, 'I Promessi Sposi', 'Mondadori', 1);
INSERT INTO Libro (id, titolo, editore, autore_id) VALUES (2, 'La Divina Commedia', 'Garzanti', 2);
INSERT INTO Libro (id, titolo, editore, autore_id) VALUES (3, 'Il Barone Rampante', 'Einaudi', 3);
INSERT INTO Libro (id, titolo, editore, autore_id) VALUES (4, 'Le Città Invisibili', 'Einaudi', 3);
