CREATE TABLE products (
    id          BIGINT         NOT NULL AUTO_INCREMENT PRIMARY KEY,
    category_id BIGINT         NOT NULL,
    name        VARCHAR(200)   NOT NULL,
    price       DECIMAL(12, 2) NOT NULL CHECK (price >= 0),
    active      BOOLEAN        NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_products_category FOREIGN KEY (category_id) REFERENCES categories (id)
);



