CREATE DATABASE IF NOT EXISTS abc;
USE abc;

-- 1. Create the test_runs table & 2. Add constraints
CREATE TABLE test_runs (
    id INT PRIMARY KEY,
    test_name VARCHAR(100) NOT NULL,
    module VARCHAR(30),
    status VARCHAR(10),
    duration TIME,
    run_date DATE,
    CHECK (status IN ('PASS', 'FAIL', 'SKIP'))
);

-- 3. Insert 10 rows across 3 modules
INSERT INTO test_runs
(id, test_name, module, status, duration, run_date)
VALUES
(1, 'verify_login', 'Login', 'PASS', '00:00:05', '2026-12-20'),
(2, 'verify_password', 'Login', 'FAIL', '00:00:25', '2026-12-21'),
(3, 'check_logout', 'Login', 'PASS', '00:00:09', '2026-12-22'),
(4, 'verify_cart', 'Cart', 'SKIP', '00:00:18', '2026-12-23'),
(5, 'add_to_cart', 'Cart', 'FAIL', '00:00:30', '2026-12-24'),
(6, 'remove_from_cart', 'Cart', 'PASS', '00:00:11', '2026-12-25'),
(7, 'verify_payment', 'Payment', 'FAIL', '00:00:35', '2026-12-26'),
(8, 'check_card_details', 'Payment', 'PASS', '00:00:15', '2026-12-27'),
(9, 'verify_upi', 'Payment', 'SKIP', '00:00:22', '2026-12-28'),
(10, 'refund_payment', 'Payment', 'PASS', '00:00:08', '2026-12-29');

-- 4. List all FAIL tests, newest first
select * from test_runs
where status = 'FAIL'
order by run_date desc;

-- 5. Find tests in Login or Cart slower than 2000 ms
select * from test_runs
where duration > '00:00:02';

-- 6. Find test names starting with "verify"
select * from test_runs
where test_name like 'verify%';

-- 7. Find the 3 slowest tests
select * from test_runs 
order by duration desc LIMIT 3;

-- 8. Mark one SKIP test as PASS; delete one row
UPDATE test_runs
SET status = 'PASS'
WHERE id = 4;
DELETE FROM test_runs
WHERE id = 10;

select * from test_runs;