CREATE TABLE container_inventory (
    port_id VARCHAR(50) NOT NULL,
    container_type VARCHAR(20) NOT NULL,
    available_containers INT NOT NULL DEFAULT 0,
    last_updated TIMESTAMP,
    
    PRIMARY KEY (port_id, container_type)
);