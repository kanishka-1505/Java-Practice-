CREATE database school;
USE school;
CREATE TABLE student(
name VARCHAR(20),
roll_no INT PRIMARY KEY,
class VARCHAR(10)
);
INSERT INTO student (name, roll_no, class)
VALUES
('Aarav', 101, '10th'),
('Priya', 102, '10th'),
('Rahul', 103, '11th'),
('Ananya', 104, '12th'),
('Rohan', 105, '11th'),
('Sneha', 106, '10th'),
('Karan', 107, '12th'),
('Ishita', 108, '11th'),
('Aditya', 109, '12th'),
('Meera', 110, '10th');

-- select based on condition
SELECT * FROM student;
select  name , roll_n from student
where roll_no>105;

-- UPDATE
UPDATE student 
SET class = '11th'
where roll_no = 109;
SELECT * FROM student;

-- DELETE 
DELETE from student 
where roll_no = 110;
SELECT * FROM student;

-- sorting(orderby)
select * from student 
order by name;

-- like (%) pattern matching 
select * from student 
where name like '%a';

-- inserting new column / alter table 
ALTER TABLE student
ADD marks INT;
UPDATE student SET marks = 85 WHERE roll_no = 101;
UPDATE student SET marks = 92 WHERE roll_no = 102;
UPDATE student SET marks = 76 WHERE roll_no = 103;
UPDATE student SET marks = 95 WHERE roll_no = 104;
UPDATE student SET marks = 68 WHERE roll_no = 105;
UPDATE student SET marks = 88 WHERE roll_no = 106;
UPDATE student SET marks = 79 WHERE roll_no = 107;
UPDATE student SET marks = 91 WHERE roll_no = 108;
UPDATE student SET marks = 73 WHERE roll_no = 109;

-- aggrigate functions
select count(*) from student;         -- count 
select AVG(marks) , class from student  -- average 
group by class ;
select min(marks) from student;       -- minimum 
select max(marks) from student;       -- maximum


Create table subject(
sub_name varchar(50),
code int primary key,
st_id int);

INSERT INTO subject (sub_name, code, st_id)
VALUES
('Java Programming', 201, 101),
('Python Programming', 202, 102),
('Database Management', 203, 103),
('Data Structures', 204, 104),
('Operating Systems', 205, 105),
('Computer Networks', 206, 106),
('Machine Learning', 207, 107),
('Artificial Intelligence', 208, 108),
('Web Development', 209, 109),
('Software Engineering', 210, 110);

create table faculty(
fac_id int(10),
subject varchar(50)
);

INSERT INTO faculty(fac_id, subject)
VALUES
(301, 'Java Programming'),
(302, 'Python Programming'),
(303, 'Database Management'),
(304, 'Data Structures'),
(305, 'Operating Systems'),
(306, 'Computer Networks'),
(307, 'Machine Learning'),
(308, 'Artificial Intelligence'),
(309, 'Web Development'),
(310, 'Software Engineering');

ALTER TABLE subject
RENAME COLUMN st_id TO roll_no;

-- INNER JOIN 
select student.name , student.roll_no , subject.sub_name
from student 
inner join subject 
on student.roll_no = subject.roll_no;

-- left Join
SELECT student.name, subject.sub_name
FROM student
LEFT JOIN subject
ON student.roll_no = subject.roll_no;

-- right join 
SELECT student.name, subject.sub_name
FROM student
RIGHT JOIN subject
ON student.roll_no = subject.roll_no;

-- full outer join 
SELECT student.name, subject.sub_name
FROM student
LEFT JOIN subject
ON student.roll_no = subject.roll_no
UNION
SELECT student.name, subject.sub_name
FROM student
RIGHT JOIN subject
ON student.roll_no = subject.roll_no;

-- cross join 
SELECT student.name, faculty.subject
FROM student
CROSS JOIN faculty;

-- self join 
SELECT 
    s1.name AS Student1,
    s2.name AS Student2,
    s1.class
FROM student s1
JOIN student s2
ON s1.class = s2.class
AND s1.roll_no < s2.roll_no;

-- natural join 
SELECT *
FROM student
NATURAL JOIN subject;

-- join all three tables 
SELECT 
    student.roll_no,
    student.name,
    student.class,
    subject.sub_name,
    faculty.fac_id
FROM student
INNER JOIN subject
ON student.roll_no = subject.roll_no
INNER JOIN faculty
ON subject.sub_name = faculty.subject;

-- VIEW CREATION 
create view student_view as
select name , roll_no , class
from student ; 
select * from student_view;

-- INDEX CREATION 
Create INDEX idx_name 
ON student(name);

SELECT * FROM student  -- searching using index
WHERE name = 'Aarav';
