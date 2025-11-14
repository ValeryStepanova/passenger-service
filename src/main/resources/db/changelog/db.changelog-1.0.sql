--liquibase formatted sql

--changeset severin:1
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE IF NOT EXISTS passengers (
    id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL UNIQUE DEFAULT gen_random_uuid(),
    name VARCHAR(64) NOT NULL UNIQUE,
    phone VARCHAR(64),
    email VARCHAR(64) NOT NULL,
    status VARCHAR(64)
    );

