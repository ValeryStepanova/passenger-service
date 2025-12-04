--liquibase formatted sql

--changeset severin:1
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE IF NOT EXISTS passengers (
    uuid UUID PRIMARY KEY,
    name VARCHAR(64) NOT NULL UNIQUE,
    phone VARCHAR(64),
    email VARCHAR(64) NOT NULL,
    status VARCHAR(64)
    );

