CREATE TABLE client (
    id IDENTITY PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    CONSTRAINT client_name_length_check CHECK (LENGTH(name) >= 2 AND LENGTH(name) <= 50)
);