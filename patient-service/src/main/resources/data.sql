-- Ensure the 'patient' table exists
CREATE TABLE IF NOT EXISTS patient
(
    id              UUID PRIMARY KEY,
    name            VARCHAR(255)        NOT NULL,
    email           VARCHAR(255) UNIQUE NOT NULL,
    address         VARCHAR(255)        NOT NULL,
    date_of_birth   DATE                NOT NULL,
    registration_date DATE                NOT NULL
);

-- Insert well-known UUIDs for specific patients
INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '123e4567-e89b-12d3-a456-426614174000',
       'Juan Dela Cruz',
       'juan.delacruz@email.ph',
       '123 Rizal Ave, Manila',
       '1983-04-22',
       '2025-02-14'
WHERE NOT EXISTS (SELECT 1
                  FROM patient
                  WHERE id = '123e4567-e89b-12d3-a456-426614174000');

INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '123e4567-e89b-12d3-a456-426614174001',
       'Maria Clara Santos',
       'maria.santos@email.ph',
       '456 Bonifacio St, Quezon City',
       '1991-07-19',
       '2025-01-05'
WHERE NOT EXISTS (SELECT 1
                  FROM patient
                  WHERE id = '123e4567-e89b-12d3-a456-426614174001');

INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '123e4567-e89b-12d3-a456-426614174002',
       'Jose Rizal',
       'jose.rizal@email.ph',
       '789 Mabini St, Caloocan',
       '1979-12-03',
       '2024-10-11'
WHERE NOT EXISTS (SELECT 1
                  FROM patient
                  WHERE id = '123e4567-e89b-12d3-a456-426614174002');

INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '123e4567-e89b-12d3-a456-426614174003',
       'Andres Bonifacio',
       'andres.bonifacio@email.ph',
       '321 Katipunan Ave, Makati',
       '1986-02-28',
       '2025-03-21'
WHERE NOT EXISTS (SELECT 1
                  FROM patient
                  WHERE id = '123e4567-e89b-12d3-a456-426614174003');

INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '123e4567-e89b-12d3-a456-426614174004',
       'Gabriela Silang',
       'gabriela.silang@email.ph',
       '654 Aguinaldo Hwy, Cavite',
       '1996-11-09',
       '2026-01-15'
WHERE NOT EXISTS (SELECT 1
                  FROM patient
                  WHERE id = '123e4567-e89b-12d3-a456-426614174004');

-- Insert well-known UUIDs for specific patients
INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '223e4567-e89b-12d3-a456-426614174005',
       'Emilio Aguinaldo',
       'emilio.aguinaldo@email.ph',
       '111 Maginhawa St, Quezon City',
       '1987-08-13',
       '2025-12-02'
WHERE NOT EXISTS (SELECT 1 FROM patient WHERE id = '223e4567-e89b-12d3-a456-426614174005');

INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '223e4567-e89b-12d3-a456-426614174006',
       'Corazon Aquino',
       'corazon.aquino@email.ph',
       '222 Taft Ave, Manila',
       '1993-03-27',
       '2026-02-28'
WHERE NOT EXISTS (SELECT 1 FROM patient WHERE id = '223e4567-e89b-12d3-a456-426614174006');

INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '223e4567-e89b-12d3-a456-426614174007',
       'Lapu-Lapu',
       'lapu.lapu@email.ph',
       '333 Mactan Rd, Cebu City',
       '1977-05-16',
       '2025-07-19'
WHERE NOT EXISTS (SELECT 1 FROM patient WHERE id = '223e4567-e89b-12d3-a456-426614174007');

INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '223e4567-e89b-12d3-a456-426614174008',
       'Apolinario Mabini',
       'apolinario.mabini@email.ph',
       '444 Batangas St, Batangas City',
       '1990-10-05',
       '2026-03-10'
WHERE NOT EXISTS (SELECT 1 FROM patient WHERE id = '223e4567-e89b-12d3-a456-426614174008');

INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '223e4567-e89b-12d3-a456-426614174009',
       'Melchora Aquino',
       'melchora.aquino@email.ph',
       '555 Balintawak, Quezon City',
       '1994-01-22',
       '2025-11-23'
WHERE NOT EXISTS (SELECT 1 FROM patient WHERE id = '223e4567-e89b-12d3-a456-426614174009');

INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '223e4567-e89b-12d3-a456-426614174010',
       'Lea Salonga',
       'lea.salonga@email.ph',
       '666 Broadway St, Pasig',
       '1981-06-30',
       '2026-01-03'
WHERE NOT EXISTS (SELECT 1 FROM patient WHERE id = '223e4567-e89b-12d3-a456-426614174010');

INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '223e4567-e89b-12d3-a456-426614174011',
       'Fernando Poe Jr',
       'fpj@email.ph',
       '777 Roosevelt Ave, Quezon City',
       '1985-09-18',
       '2025-08-08'
WHERE NOT EXISTS (SELECT 1 FROM patient WHERE id = '223e4567-e89b-12d3-a456-426614174011');

INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '223e4567-e89b-12d3-a456-426614174012',
       'Pia Wurtzbach',
       'pia.wurtzbach@email.ph',
       '888 Makati Ave, Makati',
       '1992-02-14',
       '2025-04-17'
WHERE NOT EXISTS (SELECT 1 FROM patient WHERE id = '223e4567-e89b-12d3-a456-426614174012');

INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '223e4567-e89b-12d3-a456-426614174013',
       'Manny Pacquiao',
       'manny.pacquiao@email.ph',
       '999 General Santos City',
       '1978-08-25',
       '2026-02-05'
WHERE NOT EXISTS (SELECT 1 FROM patient WHERE id = '223e4567-e89b-12d3-a456-426614174013');

INSERT INTO patient (id, name, email, address, date_of_birth, registration_date)
SELECT '223e4567-e89b-12d3-a456-426614174014',
       'Sarah Geronimo',
       'sarah.geronimo@email.ph',
       '1010 Taft Ave, Manila',
       '1988-12-11',
       '2026-03-21'
WHERE NOT EXISTS (SELECT 1 FROM patient WHERE id = '223e4567-e89b-12d3-a456-426614174014');