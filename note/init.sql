

CREATE TABLE students(
   id_student VARCHAR(50) ,
   nom VARCHAR(50)  NOT NULL,
   prenom VARCHAR(50) ,
   date_de_naissance DATE NOT NULL,
   PRIMARY KEY(id_student)
);

CREATE TABLE promotion(
   id_promotion VARCHAR(50) ,
   libelle VARCHAR(50) ,
   annee_debut INT NOT NULL,
   PRIMARY KEY(id_promotion),
   UNIQUE(libelle)
);

CREATE TABLE courses( 
   id_courses INT,
   libelle VARCHAR(50)  NOT NULL,
   PRIMARY KEY(id_courses)
);

CREATE TABLE school_year(
   id_school_year INT,
   year_debut INT,
   year_end INT,
   PRIMARY KEY(id_school_year)
);

CREATE TABLE semester(
   id_semester INT,
   libelle VARCHAR(50)  NOT NULL,
   PRIMARY KEY(id_semester)
);

CREATE TABLE options(
   id_option VARCHAR(50) ,
   libelle VARCHAR(50) ,
   PRIMARY KEY(id_option)
);

CREATE TABLE subject(
   id_subject VARCHAR(50) ,
   libelle VARCHAR(50) ,
   coeff INT,
   credit INT,
   id_semester INT NOT NULL,
   id_courses INT NOT NULL,
   PRIMARY KEY(id_subject),
   FOREIGN KEY(id_semester) REFERENCES semester(id_semester),
   FOREIGN KEY(id_courses) REFERENCES courses(id_courses)
);

CREATE TABLE inscription(
   numero_inscription INT,
   Date_inscription DATE,
   id_courses INT NOT NULL,
   PRIMARY KEY(numero_inscription),
   FOREIGN KEY(id_courses) REFERENCES courses(id_courses)
);

CREATE TABLE session(
   id_session INT,
   date_session DATE,
   id_subject VARCHAR(50)  NOT NULL,
   PRIMARY KEY(id_session),
   FOREIGN KEY(id_subject) REFERENCES subject(id_subject)
);

CREATE TABLE note_session(
   id_student VARCHAR(50) ,
   id_session INT,
   id_school_year INT,
   note DECIMAL(15,2)  ,
   result VARCHAR(50)  NOT NULL,
   PRIMARY KEY(id_student, id_session, id_school_year),
   FOREIGN KEY(id_student) REFERENCES students(id_student),
   FOREIGN KEY(id_session) REFERENCES session(id_session),
   FOREIGN KEY(id_school_year) REFERENCES school_year(id_school_year)
);

CREATE TABLE inscription_students(
   id_student VARCHAR(50) ,
   numero_inscription INT,
   PRIMARY KEY(id_student, numero_inscription),
   FOREIGN KEY(id_student) REFERENCES students(id_student),
   FOREIGN KEY(numero_inscription) REFERENCES inscription(numero_inscription)
);

CREATE TABLE status_option_subject(
   id_subject VARCHAR(50) ,
   id_option VARCHAR(50) ,
   status VARCHAR(50) ,
   PRIMARY KEY(id_subject, id_option),
   FOREIGN KEY(id_subject) REFERENCES subject(id_subject),
   FOREIGN KEY(id_option) REFERENCES options(id_option)
);


-- ----------------------------------
-- Promotions
-- ----------------------------------
INSERT INTO promotion(id_promotion, libelle, annee_debut) VALUES
('PROM1', 'L1 Informatique', 2025),
('PROM2', 'L2 Informatique', 2024),
('PROM3', 'L1 Mathématiques', 2025);

-- ----------------------------------
-- Parcours (courses)
-- ----------------------------------
INSERT INTO courses(id_courses, libelle) VALUES
(1, 'Informatique'),
(2, 'Mathématiques');

-- ----------------------------------
-- Students
-- ----------------------------------
INSERT INTO students(id_student, nom, prenom, date_de_naissance) VALUES
('STU001','Rakoto','Lalaina','2003-05-12'),
('STU002','Rabe','Hery','2004-08-20'),
('STU003','Andri','Fanja','2003-11-03');

-- ----------------------------------
-- School Year
-- ----------------------------------
INSERT INTO school_year(id_school_year, year_debut, year_end) VALUES
(1, 2024, 2025),
(2, 2025, 2026);

-- ----------------------------------
-- Semester
-- ----------------------------------
INSERT INTO semester(id_semester, libelle) VALUES
(1, 'S1'),
(2, 'S2'),
(3, 'S3'),
(4, 'S4');

-- ----------------------------------
-- Subject
-- ----------------------------------
INSERT INTO subject(id_subject, libelle, coeff, credit, id_semester, id_courses) VALUES
('SUB001','Mathématiques Fondamentales',3,5,1,1),
('SUB002','Algorithmique',4,5,1,1),
('SUB003','Physique',3,4,1,2),
('SUB004','Analyse',4,5,2,2),
('SUB005','Bases de données',3,4,2,1);

-- ----------------------------------
-- Session
-- ----------------------------------
INSERT INTO session(id_session, date_session, id_subject) VALUES
(1,'2025-01-15','SUB001'),
(2,'2025-01-20','SUB002'),
(3,'2025-02-05','SUB003'),
(4,'2025-06-10','SUB004'),
(5,'2025-06-15','SUB005');

-- ----------------------------------
-- Note_session
-- ----------------------------------
INSERT INTO note_session(id_student, id_session, id_school_year, note, result) VALUES
('STU001',1,2,15.5,'PASS'),
('STU001',2,2,14.0,'PASS'),
('STU001',5,2,12.5,'PASS'),
('STU002',1,2,10.0,'PASS'),
('STU002',2,2,8.5,'FAIL'),
('STU003',3,2,16.0,'PASS'),
('STU003',4,2,14.5,'PASS');

-- ----------------------------------
-- Inscription
-- ----------------------------------
INSERT INTO inscription(numero_inscription, Date_inscription, id_courses) VALUES
(1,'2025-01-10',1),
(2,'2025-01-12',2);

-- ----------------------------------
-- Inscription_students
-- ----------------------------------
INSERT INTO inscription_students(id_student, numero_inscription) VALUES
('STU001',1),
('STU002',1),
('STU003',2);

-- ----------------------------------
-- Options
-- ----------------------------------
INSERT INTO options(id_option, libelle) VALUES
('OPT001','Option IA'),
('OPT002','Option Réseaux');

-- ----------------------------------
-- Status_option_subject
-- ----------------------------------
INSERT INTO status_option_subject(id_subject, id_option, status) VALUES
('SUB002','OPT001','Obligatoire'),
('SUB004','OPT002','Facultatif');
