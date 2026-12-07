-- Du lieu mau
INSERT INTO categories (name, images) VALUES ('Điện thoại', 'https://placehold.co/120x80?text=Phone');
INSERT INTO categories (name, images) VALUES ('Laptop', 'https://placehold.co/120x80?text=Laptop');
INSERT INTO categories (name, images) VALUES ('Phụ kiện', 'https://placehold.co/120x80?text=Accessory');

INSERT INTO products (title, quantity, description, price, category_id) VALUES ('iPhone 15', 10, 'Điện thoại Apple', 21990000, 1);
INSERT INTO products (title, quantity, description, price, category_id) VALUES ('Samsung Galaxy S24', 8, 'Điện thoại Samsung', 18990000, 1);
INSERT INTO products (title, quantity, description, price, category_id) VALUES ('Xiaomi Redmi Note 13', 15, 'Điện thoại Xiaomi', 4990000, 1);
INSERT INTO products (title, quantity, description, price, category_id) VALUES ('MacBook Air M3', 5, 'Laptop Apple', 27990000, 2);
INSERT INTO products (title, quantity, description, price, category_id) VALUES ('Dell XPS 13', 4, 'Laptop Dell', 32990000, 2);
INSERT INTO products (title, quantity, description, price, category_id) VALUES ('Asus Vivobook 15', 12, 'Laptop Asus', 13490000, 2);
INSERT INTO products (title, quantity, description, price, category_id) VALUES ('Tai nghe AirPods Pro', 20, 'Phụ kiện Apple', 5490000, 3);
INSERT INTO products (title, quantity, description, price, category_id) VALUES ('Sạc nhanh 65W', 50, 'Phụ kiện sạc', 690000, 3);
INSERT INTO products (title, quantity, description, price, category_id) VALUES ('Chuột Logitech M331', 30, 'Chuột không dây', 390000, 3);
