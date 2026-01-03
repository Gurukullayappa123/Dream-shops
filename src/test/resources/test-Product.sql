
INSERT INTO product (id, name, description, brand, price, inventory)
VALUES (23, 'Test Product', 'Sample for test', 'gg', 500.0, 10),
(33, 'gg', 'Sample for test', 'gg', 500.0, 10);


INSERT INTO category (id, name)
 VALUES (2, 'Electronics'),
 (4,'watch');

INSERT INTO product (id, name, description, brand, price, inventory, category_id)
VALUES (5, 'GG Product', 'Sample for test', 'gg', 500.0, 10, 2),
(6, 'gg', 'Sample for test', 'gg', 500.0, 10, 4);

