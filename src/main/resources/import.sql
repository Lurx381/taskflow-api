-- Drop tables if they exist
DROP TABLE IF EXISTS Task;
DROP TABLE IF EXISTS Project;
DROP TABLE IF EXISTS User;

-- Create User table
CREATE TABLE User (
                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                      name VARCHAR(255),
                      email VARCHAR(255)
);

-- Create Project table
CREATE TABLE Project (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         name VARCHAR(255),
                         owner_id BIGINT,
                         CONSTRAINT fk_owner FOREIGN KEY (owner_id) REFERENCES User(id)
);

-- Create Task table
CREATE TABLE Task (
                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                      name VARCHAR(255),
                      description VARCHAR(500),
                      status VARCHAR(50),
                      deadline TIMESTAMP,
                      project_id BIGINT,
                      CONSTRAINT fk_project FOREIGN KEY (project_id) REFERENCES Project(id)
);

-- Insert dummy users
INSERT INTO User (name, email) VALUES ('Alice Smith', 'alice@example.com');
INSERT INTO User (name, email) VALUES ('Bob Johnson', 'bob@example.com');

-- Insert dummy projects
INSERT INTO Project (name, owner_id) VALUES ('Project Apollo', 1);
INSERT INTO Project (name, owner_id) VALUES ('Project Zeus', 2);

-- Insert dummy tasks
INSERT INTO Task (name, description, status, deadline, project_id) VALUES
    ('Design UI', 'Create initial mockups for the app', 'IN_PROGRESS', '2025-09-15 12:00:00', 1);

INSERT INTO Task (name, description, status, deadline, project_id) VALUES
    ('Setup Database', 'Initialize H2 in-memory DB', 'PENDING', '2025-09-10 09:00:00', 1);

INSERT INTO Task (name, description, status, deadline, project_id) VALUES
    ('Write API', 'Implement REST endpoints', 'DONE', '2025-09-05 17:00:00', 2);

INSERT INTO Task (name, description, status, deadline, project_id) VALUES
    ('Testing', 'Unit and integration tests', 'PENDING', '2025-09-20 15:00:00', 2);
