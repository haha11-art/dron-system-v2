-- 无人机信息表
-- 注意：此脚本同时兼容 SQLite 和 MySQL
CREATE TABLE IF NOT EXISTS sys_drone (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    drone_code VARCHAR(50) NOT NULL UNIQUE,
    model VARCHAR(100) NOT NULL,
    serial_number VARCHAR(100) NOT NULL,
    manufacturer VARCHAR(100),
    purchase_date DATE,
    purchase_price DECIMAL(10,2),
    max_flight_time INT,
    max_flight_distance INT,
    max_flight_altitude INT,
    max_payload INT,
    camera_resolution VARCHAR(50),
    gps_enabled TINYINT DEFAULT 1,
    status VARCHAR(20) DEFAULT '正常',
    storage_location VARCHAR(200),
    responsible_person VARCHAR(50),
    last_maintenance_date DATE,
    remark VARCHAR(500),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    create_by VARCHAR(50),
    update_by VARCHAR(50),
    deleted TINYINT DEFAULT 0
);

-- 创建索引
CREATE INDEX IF NOT EXISTS idx_model ON sys_drone(model);
CREATE INDEX IF NOT EXISTS idx_serial_number ON sys_drone(serial_number);
CREATE INDEX IF NOT EXISTS idx_status ON sys_drone(status);

-- 用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    real_name VARCHAR(50),
    email VARCHAR(100),
    phone VARCHAR(20),
    status TINYINT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 创建用户名索引
CREATE INDEX IF NOT EXISTS idx_username ON sys_user(username);
