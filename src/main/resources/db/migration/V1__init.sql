CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL
);

CREATE TABLE qrcode (
    id SERIAL PRIMARY KEY,
    qrcode UUID NOT NULL UNIQUE,
    user_id INTEGER NOT NULL,

    CONSTRAINT fk_users
    FOREIGN KEY (user_id)
    REFERENCES users(id)
    ON DELETE CASCADE
);