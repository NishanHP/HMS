-- V1: extensions + users (module: identity)

CREATE EXTENSION IF NOT EXISTS btree_gist;   -- needed later for the no-double-booking constraint

CREATE TABLE users (
                       id                 UUID        PRIMARY KEY DEFAULT gen_random_uuid(),
                       iam_subject        TEXT        NOT NULL UNIQUE,          -- JWT "sub" from Keycloak
                       email              TEXT,
                       display_name       TEXT,
                       subscription_tier  TEXT        NOT NULL DEFAULT 'STANDARD'
                           CHECK (subscription_tier IN ('STANDARD', 'PREMIER')),
                       created_at         TIMESTAMPTZ NOT NULL DEFAULT now(),
                       updated_at         TIMESTAMPTZ NOT NULL DEFAULT now()
);