CREATE TABLE makeup (
                        id SERIAL PRIMARY KEY,
                        name VARCHAR(255) NOT NULL,
                        brand VARCHAR(255) NOT NULL,
                        category VARCHAR(50) NOT NULL,
                        price DECIMAL(10,2) NOT NULL,
                        description TEXT,
                        stock INTEGER NOT NULL DEFAULT 0,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);