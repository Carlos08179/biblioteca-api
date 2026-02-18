CREATE DATABASE biblioteca;
USE biblioteca;

CREATE TABLE autores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    nacionalidad VARCHAR(50)
);

CREATE TABLE libros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    anio INT,
    autor_id INT,
    FOREIGN KEY (autor_id) REFERENCES autores(id)
);

-- Datos de prueba
INSERT INTO autores (nombre, nacionalidad) VALUES ('Gabriel García Márquez', 'Colombiana');
INSERT INTO autores (nombre, nacionalidad) VALUES ('Octavio Paz', 'Mexicana');
INSERT INTO libros (titulo, anio, autor_id) VALUES ('Cien años de soledad', 1967, 1);
INSERT INTO libros (titulo, anio, autor_id) VALUES ('El laberinto de la soledad', 1950, 2);
