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



