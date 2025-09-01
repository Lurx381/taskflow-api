DROP DATABASE IF EXISTS mydb;
CREATE DATABASE mydb;
DROP TABLE IF EXISTS app_user CASCADE;
DROP TABLE IF EXISTS project CASCADE;
DROP TABLE IF EXISTS task CASCADE;

CREATE TABLE app_user (
                          id BIGSERIAL PRIMARY KEY,
                          name VARCHAR(255),
                          email VARCHAR(255)
);

CREATE TABLE project (
                         id BIGSERIAL PRIMARY KEY,
                         name VARCHAR(255),
                         owner_id BIGINT,
                         CONSTRAINT fk_owner FOREIGN KEY (owner_id) REFERENCES app_user(id)
);

CREATE TABLE task (
                      id BIGSERIAL PRIMARY KEY,
                      name VARCHAR(255),
                      description VARCHAR(500),
                      status VARCHAR(50),
                      deadline TIMESTAMP,
                      project_id BIGINT,
                      CONSTRAINT fk_project FOREIGN KEY (project_id) REFERENCES project(id)
);

-- Users
INSERT INTO app_user (name, email) VALUES ('Alice Smith', 'alice@example.com');
INSERT INTO app_user (name, email) VALUES ('Bob Johnson', 'bob@example.com');

-- Projects
INSERT INTO project (name, owner_id) VALUES ('Project Apollo', 1);
INSERT INTO project (name, owner_id) VALUES ('Project Zeus', 2);