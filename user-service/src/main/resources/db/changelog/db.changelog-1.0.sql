--liquibase formatted sql

--changeset vtsimafeyeu:1
CREATE TABLE IF NOT EXISTS users
(
    id           BIGSERIAL PRIMARY KEY,
    username     VARCHAR(255) NOT NULL UNIQUE,
    email        VARCHAR(255) NOT NULL UNIQUE,
    password     VARCHAR(255)
    );
-- rollback DROP TABLE users;

--changeset vtsimafeyeu:2
ALTER TABLE users ADD COLUMN IF NOT EXISTS role VARCHAR(32);
UPDATE users SET role = 'USER' WHERE role IS NULL;
ALTER TABLE users ALTER COLUMN role SET NOT NULL;
