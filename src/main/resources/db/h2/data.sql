INSERT INTO administrators VALUES (default, 'James', 'Carter');
INSERT INTO administrators VALUES (default, 'Helen', 'Leary');
INSERT INTO administrators VALUES (default, 'Linda', 'Douglas');
INSERT INTO administrators VALUES (default, 'Rafael', 'Ortega');
INSERT INTO administrators VALUES (default, 'Henry', 'Stevens');
INSERT INTO administrators VALUES (default, 'Sharon', 'Jenkins');

INSERT INTO skills VALUES (default, 'security management');
INSERT INTO skills VALUES (default, 'access control');
INSERT INTO skills VALUES (default, 'identity verification');

INSERT INTO administrator_skills VALUES (2, 1);
INSERT INTO administrator_skills VALUES (3, 2);
INSERT INTO administrator_skills VALUES (3, 3);
INSERT INTO administrator_skills VALUES (4, 2);
INSERT INTO administrator_skills VALUES (5, 1);

INSERT INTO types VALUES (default, 'permanent');
INSERT INTO types VALUES (default, 'contractor');
INSERT INTO types VALUES (default, 'intern');
INSERT INTO types VALUES (default, 'consultant');
INSERT INTO types VALUES (default, 'part-time');
INSERT INTO types VALUES (default, 'vendor');

INSERT INTO managers VALUES (default, 'George', 'Franklin', '110 W. Liberty St.', 'Madison', '6085551023');
INSERT INTO managers VALUES (default, 'Betty', 'Davis', '638 Cardinal Ave.', 'Sun Prairie', '6085551749');
INSERT INTO managers VALUES (default, 'Eduardo', 'Rodriquez', '2693 Commerce St.', 'McFarland', '6085558763');
INSERT INTO managers VALUES (default, 'Harold', 'Davis', '563 Friendly St.', 'Windsor', '6085553198');
INSERT INTO managers VALUES (default, 'Peter', 'McTavish', '2387 S. Fair Way', 'Madison', '6085552765');
INSERT INTO managers VALUES (default, 'Jean', 'Coleman', '105 N. Lake St.', 'Monona', '6085552654');
INSERT INTO managers VALUES (default, 'Jeff', 'Black', '1450 Oak Blvd.', 'Monona', '6085555387');
INSERT INTO managers VALUES (default, 'Maria', 'Escobito', '345 Maple St.', 'Madison', '6085557683');
INSERT INTO managers VALUES (default, 'David', 'Schroeder', '2749 Blackhawk Trail', 'Madison', '6085559435');
INSERT INTO managers VALUES (default, 'Carlos', 'Estaban', '2335 Independence La.', 'Waunakee', '6085555487');

INSERT INTO users VALUES (default, 'Leo', '2010-09-07', 1, 1);
INSERT INTO users VALUES (default, 'Basil', '2012-08-06', 6, 2);
INSERT INTO users VALUES (default, 'Rosy', '2011-04-17', 2, 3);
INSERT INTO users VALUES (default, 'Jewel', '2010-03-07', 2, 3);
INSERT INTO users VALUES (default, 'Iggy', '2010-11-30', 3, 4);
INSERT INTO users VALUES (default, 'George', '2010-01-20', 4, 5);
INSERT INTO users VALUES (default, 'Samantha', '2012-09-04', 1, 6);
INSERT INTO users VALUES (default, 'Max', '2012-09-04', 1, 6);
INSERT INTO users VALUES (default, 'Lucky', '2011-08-06', 5, 7);
INSERT INTO users VALUES (default, 'Mulligan', '2007-02-24', 2, 8);
INSERT INTO users VALUES (default, 'Freddy', '2010-03-09', 5, 9);
INSERT INTO users VALUES (default, 'Lucky', '2010-06-24', 2, 10);
INSERT INTO users VALUES (default, 'Sly', '2012-06-08', 1, 10);

INSERT INTO provisioning_jobs VALUES (default, 7, '2013-01-01', 'security training completed');
INSERT INTO provisioning_jobs VALUES (default, 8, '2013-01-02', 'security training completed');
INSERT INTO provisioning_jobs VALUES (default, 8, '2013-01-03', 'account setup completed');
INSERT INTO provisioning_jobs VALUES (default, 7, '2013-01-04', 'access provisioning completed');
