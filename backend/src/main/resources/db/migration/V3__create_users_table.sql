CREATE TABLE users (
                     id          VARCHAR(36)  NOT NULL PRIMARY KEY,
                     email       VARCHAR(255) NOT NULL UNIQUE,
                     password    VARCHAR(255) NOT NULL,
                     name        VARCHAR(255) NOT NULL,
                     role        INTEGER      NOT NULL,
                     currentLevel        INTEGER      NOT NULL,
                     created_at  TIMESTAMP    NOT NULL DEFAULT NOW()
);