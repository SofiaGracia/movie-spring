DROP DATABASE IF EXISTS MovieDB;

CREATE DATABASE MovieDB CHARACTER SET utf8mb4;

USE MovieDB;

CREATE TABLE genre ( 
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(20),
  description VARCHAR(100)
)CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE actor (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  dni VARCHAR(10),
  name VARCHAR(100) NOT NULL,
  surname VARCHAR(100) NOT NULL,
  age INT NOT NULL,
  genre BIGINT UNSIGNED,
  city VARCHAR(100),
  email VARCHAR(100) NOT NULL,
  CONSTRAINT FK_GENRE FOREIGN KEY (genre) REFERENCES genre(id) ON DELETE CASCADE
)CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE movie (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(100) NOT NULL,
  director VARCHAR(50) NOT NULL,
  duration_min INT NOT NULL,
  num_viewers INT DEFAULT 0
)CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE mymovies (
  actor BIGINT UNSIGNED NOT NULL,
  movie BIGINT UNSIGNED NOT NULL,
  FOREIGN KEY (actor) REFERENCES actor(id) ON DELETE CASCADE,
  FOREIGN KEY (movie) REFERENCES movie(id) ON DELETE CASCADE,
  PRIMARY KEY (actor, movie)
)CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

INSERT INTO genre (name, description) VALUES ('ACTION', 'Action and adventure movies');
INSERT INTO genre (name, description) VALUES ('DRAMA', 'Movies with emotional storytelling');
INSERT INTO genre (name, description) VALUES ('COMEDY', 'Funny and entertaining movies');
INSERT INTO genre (name, description) VALUES ('HORROR', 'Scary and suspenseful movies');
INSERT INTO genre (name, description) VALUES ('SCI_FI', 'Science fiction and futuristic movies');
INSERT INTO genre (name, description) VALUES ('ANIMATION', 'Animated movies for all audiences');

INSERT INTO movie (title, director, duration_min, num_viewers) VALUES ('Inception', 'Christopher Nolan', 148, 2500000);
INSERT INTO movie (title, director, duration_min, num_viewers) VALUES ('Interstellar', 'Christopher Nolan', 169, 3200000);
INSERT INTO movie (title, director, duration_min, num_viewers) VALUES ('The Hangover', 'Todd Phillips', 100, 1800000);
INSERT INTO movie (title, director, duration_min, num_viewers) VALUES ('The Conjuring', 'James Wan', 112, 2100000);

INSERT INTO actor (dni, name, surname, age, genre, city, email) VALUES ('58392014F', 'Leonardo', 'DiCaprio', 49, 1, 'Los Angeles', 'leo@gmail.com');
INSERT INTO actor (dni, name, surname, age, genre, city, email) VALUES ('74829103H', 'Emma', 'Stone', 35, 2, 'Scottsdale', 'emma@gmail.com');
INSERT INTO actor (dni, name, surname, age, genre, city, email) VALUES ('19283746P', 'Chris', 'Hemsworth', 40, 1, 'Melbourne', 'chris@gmail.com');
INSERT INTO actor (dni, name, surname, age, genre, city, email) VALUES ('66554433L', 'Scarlett', 'Johansson', 39, 5, 'New York', 'scarlett@gmail.com');
INSERT INTO actor (dni, name, surname, age, genre, city, email) VALUES ('90817263X', 'Tom', 'Holland', 28, 3, 'London', 'tom@gmail.com');

INSERT INTO mymovies(actor, movie) VALUES (1,1), (1,2), (2,3), (3,1), (4,2), (5,4);
