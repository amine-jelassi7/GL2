--question1
SELECT DISTINCT product_name
FROM products;

--question2
SELECT *
FROM orders
WHERE shipped_date IS NULL;

--question 3
SELECT *
FROM staffs
WHERE store_id IN (SELECT store_id
                   FROM stores
                   WHERE store_name = 'Santa Cruz Bikes');

-- question 4 
SELECT staffs.*
FROM staffs
INNER JOIN stores ON staffs.store_id = stores.store_id
WHERE stores.store_name = 'Santa Cruz Bikes';

-- question 5 
SELECT *
FROM staffs
WHERE staff_id = (SELECT TOP 1 staff_id
                  FROM orders
                  GROUP BY staff_id
                  ORDER BY COUNT(order_id) DESC);

-- question 6 
SELECT TOP 1 staffs.staff_id, staffs.first_name, staffs.last_name,
       COUNT(orders.order_id) AS total_commandes
FROM staffs
INNER JOIN orders ON staffs.staff_id = orders.staff_id
GROUP BY staffs.staff_id, staffs.first_name, staffs.last_name
ORDER BY total_commandes DESC;

-- question 7
SELECT TOP 1 products.product_name
FROM products
INNER JOIN order_items ON products.product_id = order_items.product_id
GROUP BY products.product_id, products.product_name
ORDER BY SUM(order_items.quantity) DESC;

-- question 8
SELECT product_name
FROM products
WHERE product_id NOT IN (SELECT product_id
                         FROM order_items);