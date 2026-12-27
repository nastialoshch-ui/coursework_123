CREATE TABLE lkproxy_network_device (
    id BIGSERIAL PRIMARY KEY,
    ip_address_olt VARCHAR(255) NOT NULL,
    login VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    model_id VARCHAR(255),
    community_word VARCHAR(255)
);

-- Создание таблицы lkproxy_network_device_port:
CREATE TABLE lkproxy_network_device_port (
    id BIGSERIAL PRIMARY KEY,
    device_ip BIGINT REFERENCES lkproxy_network_device(id) ON DELETE CASCADE,
    ip VARCHAR(255) NOT NULL,
    port_title VARCHAR(255) NOT NULL,
    port_number INT NOT NULL
);

-- Создание таблицы lkproxy_network_device_vport:
CREATE TABLE lkproxy_network_device_vport (
    id BIGSERIAL PRIMARY KEY,
    port_id BIGINT REFERENCES lkproxy_network_device_port(id) ON DELETE CASCADE,
    virtual_port VARCHAR(255) NOT NULL,
    OltRxSignal VARCHAR(255),
    OnuRxSignal VARCHAR(255)
);
