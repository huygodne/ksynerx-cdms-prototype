-- Current data
CREATE TABLE IF NOT EXISTS products_current (
    product_id VARCHAR(100) PRIMARY KEY,
    sku VARCHAR(100) NOT NULL,
    name VARCHAR(255) NOT NULL,
    price NUMERIC(15, 2) NOT NULL,
    quantity INTEGER NOT NULL,
    payload_hash VARCHAR(64) NOT NULL,
    source_updated_at TIMESTAMP WITH TIME ZONE NOT NULL,
    last_source VARCHAR(20) NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Change Data
CREATE TABLE IF NOT EXISTS product_change_logs (
    id                BIGSERIAL PRIMARY KEY,
    product_id        VARCHAR(100) NOT NULL,
    change_type       VARCHAR(20) NOT NULL,
    payload_hash      VARCHAR(64) NOT NULL,
    payload           JSONB NOT NULL,
    source            VARCHAR(20) NOT NULL,
    source_updated_at TIMESTAMP WITH TIME ZONE NOT NULL,
    created_at        TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_product_hash UNIQUE (product_id, payload_hash)
);

CREATE INDEX IF NOT EXISTS idx_change_logs_product_id ON product_change_logs(product_id);
CREATE INDEX IF NOT EXISTS idx_change_logs_created_at ON product_change_logs(created_at DESC);