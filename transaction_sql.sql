-- Step 0: Create database and table
CREATE DATABASE testing_db;
USE testing_db;

CREATE TABLE test_runs (
    id INT PRIMARY KEY AUTO_INCREMENT,
    test_name VARCHAR(100),
    module VARCHAR(50),
    status VARCHAR(20),
    duration_ms INT,
    run_date DATE
);

-- Step 1: Insert sample records
INSERT INTO test_runs
(test_name, module, status, duration_ms, run_date)
VALUES
('Login Test', 'Java', 'PASS', 120, '2026-12-28'),
('Signup Test', 'Java', 'FAIL', 250, '2026-12-28'),
('Payment Test', 'Python', 'PASS', 180, '2026-12-29'),
('Search Test', 'Python', 'SKIP', 100, '2026-12-29'),
('API Test', 'Java', 'SKIP', 300, '2026-12-30'),
('Database Test', 'SQL', 'PASS', 150, '2026-12-30'),
('Security Test', 'SQL', 'FAIL', 400, '2026-12-30'),
('Performance Test', 'Python', 'PASS', 500, '2026-12-31');

SELECT * FROM test_runs;

-- Task 1. Create a View: module_summary
CREATE VIEW module_summary AS
SELECT
    module,
    COUNT(*) AS total_runs,
    SUM(status = 'PASS') AS passes,
    SUM(status = 'FAIL') AS fails
FROM test_runs
GROUP BY module;

SELECT * FROM module_summary;
SELECT * FROM module_summary
WHERE total_runs > 5;

-- Task 2. Add an Index and run EXPLAIN
CREATE INDEX idx_module
ON test_runs(module);
EXPLAIN
SELECT *
FROM test_runs
WHERE module = 'Java';

-- Task 3. Add a CHECK Constraint
ALTER TABLE test_runs
ADD CONSTRAINT chk_duration
CHECK (duration_ms >= 0);

-- Task 4. Perform a Safe Transaction and ROLLBACK
-- Step 1: Start transaction
START TRANSACTION;

-- Step 2: Update SKIP tests
UPDATE test_runs
SET status = 'PASS'
WHERE id IN (
    SELECT id
    FROM (
        SELECT id
        FROM test_runs
        WHERE status = 'SKIP'
    ) AS temp
);

-- Step 3: Check the changes
SELECT *
FROM test_runs
WHERE status = 'PASS';

-- Step 4: Rollback
ROLLBACK;

-- Task 5. Ask AI for 2 queries on your schema
-- Query 1: Find the failure count of each module.
SELECT
    module,
    COUNT(*) AS failed_tests
FROM test_runs
WHERE status = 'FAIL'
GROUP BY module;

-- Query 2: Find the 5 slowest test runs.
SELECT
    test_name,
    module,
    duration_ms
FROM test_runs
ORDER BY duration_ms DESC
LIMIT 5;


