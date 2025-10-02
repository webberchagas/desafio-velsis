CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    birth_date DATE NOT NULL,
    document VARCHAR(15) NOT NULL UNIQUE,
    address_line VARCHAR(255) NOT NULL,
    address_number VARCHAR(20) NOT NULL,
    city VARCHAR(100) NOT NULL,
    state VARCHAR(100) NOT NULL,
    zip_code VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL
);

-- Inserts de exemplo
INSERT INTO users (name, birth_date, document, address_line, address_number, city, state, zip_code)
VALUES ('João Silva', '1990-05-12 00:00:00', '12345678901', 'Rua das Flores', '100', 'São Paulo', 'SP', '01000-000');

INSERT INTO users (name, birth_date, document, address_line, address_number, city, state, zip_code)
VALUES ('Maria Oliveira', '1985-09-20 00:00:00', '98765432100', 'Avenida Central', '200', 'Rio de Janeiro', 'RJ', '20000-000');

INSERT INTO users (name, birth_date, document, address_line, address_number, city, state, zip_code)
VALUES ('Carlos Souza', '1995-12-01 00:00:00', '45678912300', 'Rua Bahia', '50', 'Belo Horizonte', 'MG', '30000-000');