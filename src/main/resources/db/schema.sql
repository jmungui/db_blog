-- Crear base de datos
CREATE DATABASE blogs;

USE blogs;

-- Tabla de lectores
CREATE TABLE readers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(8) NOT NULL
);

-- Tabla de blogs
CREATE TABLE blogs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(50) NOT NULL,
    description TEXT
);

-- Tabla intermedia lectores-blogs
CREATE TABLE blogs_readers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    r_id INT NOT NULL,
    b_id INT NOT NULL,
    FOREIGN KEY (r_id) REFERENCES readers(id),
    FOREIGN KEY (b_id) REFERENCES blogs(id)
);