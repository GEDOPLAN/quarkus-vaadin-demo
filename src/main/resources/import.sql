INSERT INTO customer (dateofbirth, id, firstname, lastname, interests)
VALUES ('1990-01-01', 1, 'Max', 'Mustermann', '{0,2,5}');
INSERT INTO customer (dateofbirth, id, firstname, lastname, interests)
VALUES ('1991-01-01', 2, 'Maxi', 'Mustermann', '{0,1}');

INSERT INTO booking (id, customer_id, orderdate) VALUES (1, 1, '2026-01-15');
