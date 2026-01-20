-- SESSION 1 QUERIES

DECLARE
msg VARCHAR(30):= 'I am Groot';
BEGIN
    DBMS_OUTPUT.PUT_LINE(msg);
END;
/*****************************************************/

DECLARE
NUM NUMBER := 40;
BEGIN
        IF(NUM > 30) THEN 
        DBMS_OUTPUT.PUT_LINE('NUMBER IS GREATER THAN 30');
        ELSE
        DBMS_OUTPUT.PUT_LINE('NUMBER IS LESS THAN 30');
        END IF;
END;
/*****************************************************/

DECLARE
grade CHAR(1):='B';

BEGIN
    CASE grade
    WHEN 'A' THEN DBMS_OUTPUT.PUT_LINE('EXCELLENT');
    WHEN 'B' THEN DBMS_OUTPUT.PUT_LINE('VERY GOOD');
    WHEN 'C' THEN DBMS_OUTPUT.PUT_LINE('GOOD');
    WHEN 'D' THEN DBMS_OUTPUT.PUT_LINE('AVERAGE');
    WHEN 'F' THEN DBMS_OUTPUT.PUT_LINE('FAILED');
    ELSE DBMS_OUTPUT.PUT_LINE('ENTER VALID GRADE');
    END CASE;

END;

/*****************************************************/

DECLARE
grade NUMBER:=1;

BEGIN
    LOOP
        DBMS_OUTPUT.PUT_LINE(grade);
        grade := grade + 1;
        EXIT WHEN grade > 10;
    END LOOP;

END;

/*****************************************************/

DECLARE
grade NUMBER:=30;
num Number := 30;

BEGIN
    LOOP
        -- writing squares of numbers between series
        num:=grade*grade;
        DBMS_OUTPUT.PUT_LINE(num);
        grade := grade +1;        
        EXIT WHEN grade > 40;
    END LOOP;

END;

/*****************************************************/

DECLARE
grade NUMBER:=30;
num Number := 30;

BEGIN
    WHILE num < 50 LOOP
        DBMS_OUTPUT.PUT_LINE(num);
        num := num + 2;
    END LOOP;

END;

/*****************************************************/

DECLARE
grade NUMBER:=30;
num Number := 1;

BEGIN
    FOR COUNTER in 10 .. 20 loop
        DBMS_OUTPUT.PUT_LINE(num * counter);
    END LOOP;

END;

/*****************************************************/

DECLARE
grade NUMBER:=30;
num Number := 1;

BEGIN
    FOR COUNTER in reverse 10 .. 20 loop
        DBMS_OUTPUT.PUT_LINE(num * counter);
    END LOOP;

END;

/*****************************************************/

-- CREATE TABLE

CREATE TABLE CUSTOMERS(
    ID INT NOT NULL,
    NAME VARCHAR(20) NOT NULL,
    AGE INT NOT NULL,
    ADDRESS CHAR(25),
    SALARY DECIMAL(18, 2),
    PRIMARY KEY(ID)
);

/*************************************************/

INSERT INTO CUSTOMERS (ID, NAME, AGE, ADDRESS, SALARY) VALUES
(1, 'Ravi Kumar', 28, 'Bangalore', 45000.00),
(2, 'Anita Sharma', 32, 'Delhi', 52000.50),
(3, 'Suresh Patel', 45, 'Ahmedabad', 68000.00),
(4, 'Neha Verma', 26, 'Noida', 40000.75),
(5, 'Amit Singh', 35, 'Lucknow', 58000.00),
(6, 'Pooja Nair', 30, 'Kochi', 49000.25),
(7, 'Rahul Mehta', 42, 'Mumbai', 72000.00),
(8, 'Kiran Rao', 29, 'Hyderabad', 47000.00),
(9, 'Sneha Patil', 34, 'Pune', 55000.80),
(10, 'Vikram Joshi', 38, 'Jaipur', 61000.00);

