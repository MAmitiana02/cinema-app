-- Création de la base et connexion
CREATE DATABASE cinema;
\c cinema;

-- Table rôles
CREATE TABLE roles (
  id SERIAL PRIMARY KEY,
  nom VARCHAR(50) NOT NULL UNIQUE
);

-- Table utilisateurs
CREATE TABLE utilisateurs (
  id SERIAL PRIMARY KEY,
  nom_utilisateur VARCHAR(100) NOT NULL UNIQUE,
  email VARCHAR(150) NOT NULL UNIQUE,
  mot_de_passe VARCHAR(200) NOT NULL,
  nom_complet VARCHAR(200),
  role_id INT REFERENCES roles(id),
  cree_le TIMESTAMP DEFAULT now()
);

-- Table genres
CREATE TABLE genres (
  id SERIAL PRIMARY KEY,
  nom VARCHAR(100) NOT NULL UNIQUE
);

-- Table films (titre UNIQUE pour ON CONFLICT)
CREATE TABLE films (
  id SERIAL PRIMARY KEY,
  titre VARCHAR(250) NOT NULL UNIQUE,
  description TEXT,
  duree_minutes INT,
  date_sortie DATE,
  url_affiche VARCHAR(500),
  note_moyenne NUMERIC(3,2) DEFAULT 0,
  cree_le TIMESTAMP DEFAULT now()
);

-- Table de liaison film/genre
CREATE TABLE film_genre (
  film_id INT REFERENCES films(id) ON DELETE CASCADE,
  genre_id INT REFERENCES genres(id) ON DELETE CASCADE,
  PRIMARY KEY (film_id, genre_id)
);

-- Table acteurs
CREATE TABLE acteurs (
  id SERIAL PRIMARY KEY,
  nom VARCHAR(200) NOT NULL
);

-- Table de liaison film/acteur
CREATE TABLE film_acteur (
  film_id INT REFERENCES films(id) ON DELETE CASCADE,
  acteur_id INT REFERENCES acteurs(id) ON DELETE CASCADE,
  PRIMARY KEY (film_id, acteur_id)
);

-- Cinemas et salles
CREATE TABLE cinemas (
  id SERIAL PRIMARY KEY,
  nom VARCHAR(200) NOT NULL UNIQUE,
  adresse VARCHAR(500)
);

CREATE TABLE salles (
  id SERIAL PRIMARY KEY,
  cinema_id INT REFERENCES cinemas(id),
  nom VARCHAR(100),
  nombre_sieges INT
);

CREATE TABLE sieges (
  id SERIAL PRIMARY KEY,
  salle_id INT REFERENCES salles(id),
  rang VARCHAR(10),
  numero_siege INT,
  UNIQUE (salle_id, rang, numero_siege)
);

-- Séances et réservations
CREATE TABLE seances (
  id SERIAL PRIMARY KEY,
  film_id INT REFERENCES films(id),
  salle_id INT REFERENCES salles(id),
  date_heure_debut TIMESTAMP,
  prix_centimes INT
);

CREATE TABLE reservations (
  id SERIAL PRIMARY KEY,
  utilisateur_id INT REFERENCES utilisateurs(id),
  seance_id INT REFERENCES seances(id),
  total_centimes INT,
  statut VARCHAR(50),
  reserve_le TIMESTAMP DEFAULT now()
);

CREATE TABLE reservation_sieges (
  reservation_id INT REFERENCES reservations(id) ON DELETE CASCADE,
  siege_id INT REFERENCES sieges(id),
  PRIMARY KEY (reservation_id, siege_id)
);

-- Avis
CREATE TABLE avis (
  id SERIAL PRIMARY KEY,
  utilisateur_id INT REFERENCES utilisateurs(id),
  film_id INT REFERENCES films(id),
  note INT,
  commentaire TEXT,
  cree_le TIMESTAMP DEFAULT now()
);

-- Indexes utiles
CREATE INDEX idx_seance_salle ON seances(salle_id);
CREATE INDEX idx_siege_salle ON sieges(salle_id);

-- Données initiales
INSERT INTO roles(nom) VALUES ('ADMIN'), ('USER') ON CONFLICT (nom) DO NOTHING;

INSERT INTO utilisateurs(nom_utilisateur, email, mot_de_passe, nom_complet, role_id)
VALUES 
('admin', 'admin@example.com', '$2a$10$Hk1G0NQyqG0wQx/6n5yUWejJ8kqj1b1bVvN9e1Y0QK8YzQxY7sFqG', 'Administrateur', 
  (SELECT id FROM roles WHERE nom='ADMIN' LIMIT 1)),
('user', 'user@example.com', '$2a$10$3K1s8w8x7mTq0Yv3u1qzUu9c7bJf3YbHqPz8T6rE2rF3c9kV1nSxW', 'Utilisateur Test',
  (SELECT id FROM roles WHERE nom='USER' LIMIT 1))
ON CONFLICT (nom_utilisateur) DO NOTHING;

INSERT INTO cinemas(nom, adresse) VALUES ('CinéCentral', '1 rue du Cinéma, 75000 Paris')
  ON CONFLICT (nom) DO NOTHING;

INSERT INTO salles(cinema_id, nom, nombre_sieges)
SELECT c.id, 'Salle 1', 20
FROM cinemas c
WHERE c.nom = 'CinéCentral'
ON CONFLICT (cinema_id, nom) DO NOTHING;

-- Création des sièges
INSERT INTO sieges(salle_id, rang, numero_siege)
SELECT s.id, gs.rang, gs.numero
FROM salles s
CROSS JOIN (
  SELECT CASE WHEN n <= 10 THEN 'A' ELSE 'B' END AS rang,
         CASE WHEN n <= 10 THEN n ELSE n-10 END AS numero
  FROM generate_series(1,20) AS n
) AS gs(rang, numero)
WHERE s.nom = 'Salle 1'
  AND NOT EXISTS (
    SELECT 1 FROM sieges ex WHERE ex.salle_id = s.id AND ex.rang = gs.rang AND ex.numero_siege = gs.numero
  );

-- Genres
INSERT INTO genres(nom) VALUES ('Action'), ('Drame') ON CONFLICT (nom) DO NOTHING;

-- Films
INSERT INTO films(titre, description, duree_minutes, date_sortie, url_affiche, note_moyenne)
VALUES 
('Le Grand Voyage', 'Un film épique de test.', 120, '2022-01-01', '', 0),
('Nuit de Paris', 'Drame romantique.', 95, '2021-06-15', '', 0)
ON CONFLICT (titre) DO NOTHING;

-- Film/genre
INSERT INTO film_genre(film_id, genre_id)
SELECT f.id, g.id FROM films f CROSS JOIN genres g
WHERE (f.titre = 'Le Grand Voyage' AND g.nom = 'Action')
   OR (f.titre = 'Nuit de Paris' AND g.nom = 'Drame')
ON CONFLICT (film_id, genre_id) DO NOTHING;

-- Séances
INSERT INTO seances(film_id, salle_id, date_heure_debut, prix_centimes)
SELECT f.id, s.id, (now() + interval '1 day'), 800
FROM films f, salles s
WHERE f.titre = 'Le Grand Voyage' AND s.nom = 'Salle 1'
  AND NOT EXISTS (
    SELECT 1 FROM seances ex WHERE ex.film_id = f.id AND ex.salle_id = s.id AND date_trunc('minute', ex.date_heure_debut) = date_trunc('minute', now() + interval '1 day')
  );

INSERT INTO seances(film_id, salle_id, date_heure_debut, prix_centimes)
SELECT f.id, s.id, (now() + interval '2 day'), 1000
FROM films f, salles s
WHERE f.titre = 'Nuit de Paris' AND s.nom = 'Salle 1'
  AND NOT EXISTS (
    SELECT 1 FROM seances ex WHERE ex.film_id = f.id AND ex.salle_id = s.id AND date_trunc('minute', ex.date_heure_debut) = date_trunc('minute', now() + interval '2 day')
  );

-- Exemple d'avis
INSERT INTO avis(utilisateur_id, film_id, note, commentaire)
SELECT u.id, f.id, 4, 'Très bon film.'
FROM utilisateurs u, films f
WHERE u.nom_utilisateur = 'user' AND f.titre = 'Le Grand Voyage'
  AND NOT EXISTS (
    SELECT 1 FROM avis ex WHERE ex.utilisateur_id = u.id AND ex.film_id = f.id AND ex.note = 4
  );
