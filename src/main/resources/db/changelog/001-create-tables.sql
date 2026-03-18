--liquibase formatted sql

--changeset jest220:000-create-enums
CREATE TYPE user_role AS ENUM ('STUDENT', 'PROFESSOR', 'ADMIN');
CREATE TYPE application_status AS ENUM ('PENDING', 'APPROVED', 'REJECTED', 'COMPLETED');
CREATE TYPE volunteering_status AS ENUM ('OPEN', 'CLOSED', 'COMPLETED');

--changeset jest220:001-create-users-table
create table users (
    -- общие поля
   id serial primary key,
   email varchar(255) not null unique,
   password varchar(255) not null,
   full_name varchar(255) not null,
   phone varchar(20),
   role user_role NOT NULL,
   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    -- специфичные поля для студентов
   student_card_number VARCHAR(20),
   faculty VARCHAR(100),
   course INTEGER CHECK (course > 0 AND course < 7),
   group_name VARCHAR(20),
    -- специфичные поля для преподавателей
   department VARCHAR(100),
   position VARCHAR(100)
);

CREATE INDEX idx_users_role ON users(role);

--changeset jest220:002-create-volunteering-table
CREATE TABLE volunteering (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    location TEXT,
    start_date TIMESTAMP NOT NULL,
    end_date TIMESTAMP,
    need INTEGER,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status volunteering_status DEFAULT 'OPEN',
    CONSTRAINT check_dates CHECK (end_date IS NULL OR end_date >= start_date)
);

CREATE INDEX idx_volunteering_start_date ON volunteering(start_date);

--changeset jest220:003-create-applications-table
CREATE TABLE applications (
    id SERIAL PRIMARY KEY,
    volunteering_id INTEGER REFERENCES volunteering(id) ON DELETE CASCADE,
    user_id INTEGER REFERENCES users(id) ON DELETE CASCADE,
    status application_status DEFAULT 'PENDING',
    applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    hours_logged INTEGER DEFAULT 0,
    UNIQUE(volunteering_id, user_id)
);

CREATE INDEX idx_applications_status ON applications(status);