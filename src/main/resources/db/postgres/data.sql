INSERT INTO administrators (first_name, last_name) SELECT 'James', 'Carter' WHERE NOT EXISTS (SELECT * FROM administrators WHERE id=1);
INSERT INTO administrators (first_name, last_name) SELECT 'Helen', 'Leary' WHERE NOT EXISTS (SELECT * FROM administrators WHERE id=2);
INSERT INTO administrators (first_name, last_name) SELECT 'Linda', 'Douglas' WHERE NOT EXISTS (SELECT * FROM administrators WHERE id=3);
INSERT INTO administrators (first_name, last_name) SELECT 'Rafael', 'Ortega' WHERE NOT EXISTS (SELECT * FROM administrators WHERE id=4);
INSERT INTO administrators (first_name, last_name) SELECT 'Henry', 'Stevens' WHERE NOT EXISTS (SELECT * FROM administrators WHERE id=5);
INSERT INTO administrators (first_name, last_name) SELECT 'Sharon', 'Jenkins' WHERE NOT EXISTS (SELECT * FROM administrators WHERE id=6);

INSERT INTO skills (name) SELECT 'security management' WHERE NOT EXISTS (SELECT * FROM skills WHERE name='security management');
INSERT INTO skills (name) SELECT 'access control' WHERE NOT EXISTS (SELECT * FROM skills WHERE name='access control'); 
INSERT INTO skills (name) SELECT 'identity verification' WHERE NOT EXISTS (SELECT * FROM skills WHERE name='identity verification');

INSERT INTO administrator_skills VALUES (2, 1) ON CONFLICT (administrator_id, skill_id) DO NOTHING;
INSERT INTO administrator_skills VALUES (3, 2) ON CONFLICT (administrator_id, skill_id) DO NOTHING;
INSERT INTO administrator_skills VALUES (3, 3) ON CONFLICT (administrator_id, skill_id) DO NOTHING;
INSERT INTO administrator_skills VALUES (4, 2) ON CONFLICT (administrator_id, skill_id) DO NOTHING;
INSERT INTO administrator_skills VALUES (5, 1) ON CONFLICT (administrator_id, skill_id) DO NOTHING;

INSERT INTO types (name) SELECT 'permanent' WHERE NOT EXISTS (SELECT * FROM types WHERE name='permanent');
INSERT INTO types (name) SELECT 'contractor' WHERE NOT EXISTS (SELECT * FROM types WHERE name='contractor');
INSERT INTO types (name) SELECT 'intern' WHERE NOT EXISTS (SELECT * FROM types WHERE name='intern');
INSERT INTO types (name) SELECT 'consultant' WHERE NOT EXISTS (SELECT * FROM types WHERE name='consultant');
INSERT INTO types (name) SELECT 'part-time' WHERE NOT EXISTS (SELECT * FROM types WHERE name='part-time');
INSERT INTO types (name) SELECT 'vendor' WHERE NOT EXISTS (SELECT * FROM types WHERE name='vendor');

INSERT INTO managers (first_name, last_name, address, city, telephone) SELECT 'George', 'Franklin', '110 W. Liberty St.', 'Madison', '6085551023' WHERE NOT EXISTS (SELECT * FROM managers WHERE id=1);
INSERT INTO managers (first_name, last_name, address, city, telephone) SELECT 'Betty', 'Davis', '638 Cardinal Ave.', 'Sun Prairie', '6085551749' WHERE NOT EXISTS (SELECT * FROM managers WHERE id=2);
INSERT INTO managers (first_name, last_name, address, city, telephone) SELECT 'Eduardo', 'Rodriquez', '2693 Commerce St.', 'McFarland', '6085558763' WHERE NOT EXISTS (SELECT * FROM managers WHERE id=3);
INSERT INTO managers (first_name, last_name, address, city, telephone) SELECT 'Harold', 'Davis', '563 Friendly St.', 'Windsor', '6085553198' WHERE NOT EXISTS (SELECT * FROM managers WHERE id=4);
INSERT INTO managers (first_name, last_name, address, city, telephone) SELECT 'Peter', 'McTavish', '2387 S. Fair Way', 'Madison', '6085552765' WHERE NOT EXISTS (SELECT * FROM managers WHERE id=5);
INSERT INTO managers (first_name, last_name, address, city, telephone) SELECT 'Jean', 'Coleman', '105 N. Lake St.', 'Monona', '6085552654' WHERE NOT EXISTS (SELECT * FROM managers WHERE id=6);
INSERT INTO managers (first_name, last_name, address, city, telephone) SELECT 'Jeff', 'Black', '1450 Oak Blvd.', 'Monona', '6085555387' WHERE NOT EXISTS (SELECT * FROM managers WHERE id=7);
INSERT INTO managers (first_name, last_name, address, city, telephone) SELECT 'Maria', 'Escobito', '345 Maple St.', 'Madison', '6085557683' WHERE NOT EXISTS (SELECT * FROM managers WHERE id=8);
INSERT INTO managers (first_name, last_name, address, city, telephone) SELECT 'David', 'Schroeder', '2749 Blackhawk Trail', 'Madison', '6085559435' WHERE NOT EXISTS (SELECT * FROM managers WHERE id=9);
INSERT INTO managers (first_name, last_name, address, city, telephone) SELECT 'Carlos', 'Estaban', '2335 Independence La.', 'Waunakee', '6085555487' WHERE NOT EXISTS (SELECT * FROM managers WHERE id=10);

INSERT INTO users (name, birth_date, type_id, manager_id) SELECT 'Leo', '2000-09-07', 1, 1 WHERE NOT EXISTS (SELECT * FROM users WHERE id=1);
INSERT INTO users (name, birth_date, type_id, manager_id) SELECT 'Basil', '2002-08-06', 6, 2 WHERE NOT EXISTS (SELECT * FROM users WHERE id=2);
INSERT INTO users (name, birth_date, type_id, manager_id) SELECT 'Rosy', '2001-04-17', 2, 3 WHERE NOT EXISTS (SELECT * FROM users WHERE id=3);
INSERT INTO users (name, birth_date, type_id, manager_id) SELECT 'Jewel', '2000-03-07', 2, 3 WHERE NOT EXISTS (SELECT * FROM users WHERE id=4);
INSERT INTO users (name, birth_date, type_id, manager_id) SELECT 'Iggy', '2000-11-30', 3, 4 WHERE NOT EXISTS (SELECT * FROM users WHERE id=5);
INSERT INTO users (name, birth_date, type_id, manager_id) SELECT 'George', '2000-01-20', 4, 5 WHERE NOT EXISTS (SELECT * FROM users WHERE id=6);
INSERT INTO users (name, birth_date, type_id, manager_id) SELECT 'Samantha', '1995-09-04', 1, 6 WHERE NOT EXISTS (SELECT * FROM users WHERE id=7);
INSERT INTO users (name, birth_date, type_id, manager_id) SELECT 'Max', '1995-09-04', 1, 6 WHERE NOT EXISTS (SELECT * FROM users WHERE id=8);
INSERT INTO users (name, birth_date, type_id, manager_id) SELECT 'Lucky', '1999-08-06', 5, 7 WHERE NOT EXISTS (SELECT * FROM users WHERE id=9);
INSERT INTO users (name, birth_date, type_id, manager_id) SELECT 'Mulligan', '1997-02-24', 2, 8 WHERE NOT EXISTS (SELECT * FROM users WHERE id=10);
INSERT INTO users (name, birth_date, type_id, manager_id) SELECT 'Freddy', '2000-03-09', 5, 9 WHERE NOT EXISTS (SELECT * FROM users WHERE id=11);
INSERT INTO users (name, birth_date, type_id, manager_id) SELECT 'Lucky', '2000-06-24', 2, 10 WHERE NOT EXISTS (SELECT * FROM users WHERE id=12);
INSERT INTO users (name, birth_date, type_id, manager_id) SELECT 'Sly', '2002-06-08', 1, 10 WHERE NOT EXISTS (SELECT * FROM users WHERE id=13);

INSERT INTO provisioning_jobs (user_id, job_date, description) SELECT 7, '2010-03-04', 'security training completed' WHERE NOT EXISTS (SELECT * FROM provisioning_jobs WHERE id=1);
INSERT INTO provisioning_jobs (user_id, job_date, description) SELECT 8, '2011-03-04', 'security training completed' WHERE NOT EXISTS (SELECT * FROM provisioning_jobs WHERE id=2);
INSERT INTO provisioning_jobs (user_id, job_date, description) SELECT 8, '2009-06-04', 'account setup completed' WHERE NOT EXISTS (SELECT * FROM provisioning_jobs WHERE id=3);
INSERT INTO provisioning_jobs (user_id, job_date, description) SELECT 7, '2008-09-04', 'access provisioning completed' WHERE NOT EXISTS (SELECT * FROM provisioning_jobs WHERE id=4);
