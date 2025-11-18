CREATE TABLE major (
    idMajor INT AUTO_INCREMENT PRIMARY KEY,
    label VARCHAR(50) NOT NULL
);

CREATE TABLE course (
    idCourse INT AUTO_INCREMENT PRIMARY KEY,
    courseCode VARCHAR(50) NOT NULL UNIQUE,
    label VARCHAR(100) NOT NULL,
    credit INT NOT NULL
);

CREATE TABLE academicYear (
    idAcademicYear INT AUTO_INCREMENT PRIMARY KEY,
    academicYear VARCHAR(50) NOT NULL
);

CREATE TABLE semester (
    idSemester INT AUTO_INCREMENT PRIMARY KEY,
    label VARCHAR(50) NOT NULL
);

CREATE TABLE resultType (
    idResultType INT AUTO_INCREMENT PRIMARY KEY,
    label VARCHAR(50) NOT NULL
);

CREATE TABLE mentionType (
    idMentionType INT AUTO_INCREMENT PRIMARY KEY,
    valueLabel VARCHAR(50) NOT NULL
);

CREATE TABLE studyOption (
    idStudyOption INT AUTO_INCREMENT PRIMARY KEY,
    label VARCHAR(50) NOT NULL
);

CREATE TABLE courseGroup (
    idCourseGroup INT AUTO_INCREMENT PRIMARY KEY,
    label VARCHAR(100) NOT NULL,
    minChoice INT NOT NULL DEFAULT 1,
    maxChoice INT NOT NULL DEFAULT 1
);

CREATE TABLE student (
    idStudent INT AUTO_INCREMENT PRIMARY KEY,
    lastName VARCHAR(50) NOT NULL,
    firstName VARCHAR(50) NOT NULL,
    registrationNumber VARCHAR(50) NOT NULL UNIQUE,
    birthDate DATE NULL,
    idMajor INT NOT NULL,
    CONSTRAINT fk_student_major FOREIGN KEY (idMajor) REFERENCES major(idMajor)
);

CREATE TABLE examSession (
    idExamSession INT AUTO_INCREMENT PRIMARY KEY,
    sessionDate DATE NOT NULL,
    idMentionType INT NOT NULL,
    idResultType INT NOT NULL,
    CONSTRAINT fk_examSession_mention FOREIGN KEY (idMentionType) REFERENCES mentionType(idMentionType),
    CONSTRAINT fk_examSession_result FOREIGN KEY (idResultType) REFERENCES resultType(idResultType)
);

CREATE TABLE progress (
    idProgress INT AUTO_INCREMENT PRIMARY KEY,
    idExamSession INT NOT NULL,
    idSemester INT NOT NULL,
    idStudent INT NOT NULL,
    idStudyOption INT NULL,
    CONSTRAINT fk_progress_examSession FOREIGN KEY (idExamSession) REFERENCES examSession(idExamSession),
    CONSTRAINT fk_progress_semester FOREIGN KEY (idSemester) REFERENCES semester(idSemester),
    CONSTRAINT fk_progress_student FOREIGN KEY (idStudent) REFERENCES student(idStudent),
    CONSTRAINT fk_progress_studyOption FOREIGN KEY (idStudyOption) REFERENCES studyOption(idStudyOption)
);

CREATE TABLE grade (
    idGrade INT AUTO_INCREMENT PRIMARY KEY,
    idCourse INT NOT NULL,
    idProgress INT NOT NULL,
    gradeValue DECIMAL(4,2) NOT NULL,
    resultLabel VARCHAR(5) NULL,
    CONSTRAINT fk_grade_course FOREIGN KEY (idCourse) REFERENCES course(idCourse),
    CONSTRAINT fk_grade_progress FOREIGN KEY (idProgress) REFERENCES progress(idProgress)
);

CREATE TABLE majorAcademicYear (
    idMajor INT NOT NULL,
    idAcademicYear INT NOT NULL,
    PRIMARY KEY (idMajor, idAcademicYear),
    CONSTRAINT fk_majorAcademicYear_major FOREIGN KEY (idMajor) REFERENCES major(idMajor),
    CONSTRAINT fk_majorAcademicYear_academicYear FOREIGN KEY (idAcademicYear) REFERENCES academicYear(idAcademicYear)
);

CREATE TABLE majorSemester (
    idMajor INT NOT NULL,
    idSemester INT NOT NULL,
    PRIMARY KEY (idMajor, idSemester),
    CONSTRAINT fk_majorSemester_major FOREIGN KEY (idMajor) REFERENCES major(idMajor),
    CONSTRAINT fk_majorSemester_semester FOREIGN KEY (idSemester) REFERENCES semester(idSemester)
);

CREATE TABLE courseSemester (
    idCourse INT NOT NULL,
    idSemester INT NOT NULL,
    PRIMARY KEY (idCourse, idSemester),
    CONSTRAINT fk_courseSemester_course FOREIGN KEY (idCourse) REFERENCES course(idCourse),
    CONSTRAINT fk_courseSemester_semester FOREIGN KEY (idSemester) REFERENCES semester(idSemester)
);

CREATE TABLE majorStudyOption (
    idMajor INT NOT NULL,
    idStudyOption INT NOT NULL,
    PRIMARY KEY (idMajor, idStudyOption),
    CONSTRAINT fk_majorStudyOption_major FOREIGN KEY (idMajor) REFERENCES major(idMajor),
    CONSTRAINT fk_majorStudyOption_studyOption FOREIGN KEY (idStudyOption) REFERENCES studyOption(idStudyOption)
);

CREATE TABLE optionSemester (
    idSemester INT NOT NULL,
    idStudyOption INT NOT NULL,
    PRIMARY KEY (idSemester, idStudyOption),
    CONSTRAINT fk_optionSemester_semester FOREIGN KEY (idSemester) REFERENCES semester(idSemester),
    CONSTRAINT fk_optionSemester_studyOption FOREIGN KEY (idStudyOption) REFERENCES studyOption(idStudyOption)
);

CREATE TABLE courseGroupCourse (
    idCourseGroup INT NOT NULL,
    idCourse INT NOT NULL,
    PRIMARY KEY (idCourseGroup, idCourse),
    CONSTRAINT fk_courseGroupCourse_group FOREIGN KEY (idCourseGroup) REFERENCES courseGroup(idCourseGroup),
    CONSTRAINT fk_courseGroupCourse_course FOREIGN KEY (idCourse) REFERENCES course(idCourse)
);
