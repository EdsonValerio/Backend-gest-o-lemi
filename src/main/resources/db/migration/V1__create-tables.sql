-- Tabela de Usuários (com Role para permissões)
CREATE TABLE users (
                       id SERIAL PRIMARY KEY,
                       name VARCHAR(255) NOT NULL,
                       username VARCHAR(100) NOT NULL UNIQUE, -- Login (antigo email)
                       password VARCHAR(255) NOT NULL,
                       role VARCHAR(50) NOT NULL CHECK (role IN ('ADMIN', 'USER')) -- Garante apenas esses valores
);

-- Categorias (Ex: Bebidas, Limpeza)
CREATE TABLE categories (
                            id SERIAL PRIMARY KEY,
                            name VARCHAR(100) NOT NULL UNIQUE
);

-- Produtos
CREATE TABLE products (
                          id SERIAL PRIMARY KEY,
                          name VARCHAR(255) NOT NULL,
                          description TEXT,
                          current_stock INT NOT NULL DEFAULT 0,
                          min_stock INT NOT NULL DEFAULT 0,
                          unit_price DECIMAL(10, 2), -- Preço unitário (opcional, mas bom ter)
                          category_id INT,
                          CONSTRAINT fk_product_category FOREIGN KEY (category_id) REFERENCES categories(id)
);

-- Logs de Estoque (Auditoria de Entradas e Saídas)
CREATE TABLE stock_logs (
                            id SERIAL PRIMARY KEY,
                            product_id INT NOT NULL,
                            quantity INT NOT NULL,
                            type VARCHAR(20) NOT NULL CHECK (type IN ('ENTRY', 'EXIT')),
                            reason VARCHAR(255),
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                            CONSTRAINT fk_log_product FOREIGN KEY (product_id) REFERENCES products(id)
);

-- Pedidos Internos (Cabeçalho)
CREATE TABLE internal_orders (
                                 id SERIAL PRIMARY KEY,
                                 requester_id INT NOT NULL,
                                 status VARCHAR(50) NOT NULL CHECK (status IN ('PENDING', 'APPROVED', 'REJECTED', 'COMPLETED')),
                                 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                 CONSTRAINT fk_order_user FOREIGN KEY (requester_id) REFERENCES users(id)
);

-- Itens do Pedido
CREATE TABLE order_items (
                             id SERIAL PRIMARY KEY,
                             order_id INT NOT NULL,
                             product_id INT NOT NULL,
                             quantity INT NOT NULL,
                             CONSTRAINT fk_item_order FOREIGN KEY (order_id) REFERENCES internal_orders(id),
                             CONSTRAINT fk_item_product FOREIGN KEY (product_id) REFERENCES products(id)
);

-- Consumo da Equipe
CREATE TABLE staff_consumption (
                                   id SERIAL PRIMARY KEY,
                                   user_id INT NOT NULL,
                                   product_id INT NOT NULL,
                                   quantity INT NOT NULL,
                                   date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                   CONSTRAINT fk_consumption_user FOREIGN KEY (user_id) REFERENCES users(id),
                                   CONSTRAINT fk_consumption_product FOREIGN KEY (product_id) REFERENCES products(id)
);