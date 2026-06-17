-- Clean up existing data to ensure idempotency across runs
TRUNCATE TABLE student_enrolled_courses CASCADE;
TRUNCATE TABLE student CASCADE;
TRUNCATE TABLE course CASCADE;

-- Insert courses
INSERT INTO course (course_id, course_code, course_name, credit_score) VALUES
(1, 'MTH5002', 'Pure Mathematics', 5),
(2, 'PHY2009', 'Applied Physics 2', 2),
(3, 'CS6011', 'Advanced Computing', 6);

-- Insert students
INSERT INTO student (student_id, matric_number, first_name, last_name, date_of_admission) VALUES
(1, 'E019', 'Jennifer', 'White', '2026-01-15'),
(2, 'B107', 'Ben', 'Brown', '2026-01-15'),
(3, 'E724', 'Ali', 'McCoist', '2026-03-31'),
(4, 'A771', 'Isaiah', 'Washington', '2026-01-17');

-- Insert enrollments into student_enrolled_courses
INSERT INTO student_enrolled_courses (enrolled_students_student_id, enrolled_courses_course_id) VALUES
(1, 2),
(1, 1),
(2, 3),
(3, 1),
(3, 3),
(3, 2),
(4, 2);

-- Update/Restart sequences to avoid unique key conflicts on subsequent inserts
ALTER SEQUENCE student_student_id_seq RESTART WITH 5;
ALTER SEQUENCE course_course_id_seq RESTART WITH 4;
