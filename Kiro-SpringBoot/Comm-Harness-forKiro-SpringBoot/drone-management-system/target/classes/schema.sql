-- 无人机信息管理系统数据库表结构
-- SQLite 专用版

-- 用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    real_name VARCHAR(50),
    email VARCHAR(100),
    phone VARCHAR(20),
    status INTEGER DEFAULT 1,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 角色表
CREATE TABLE IF NOT EXISTS sys_role (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    role_name VARCHAR(50) NOT NULL UNIQUE,
    role_desc VARCHAR(200),
    status INTEGER DEFAULT 1,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 用户角色关联表
CREATE TABLE IF NOT EXISTS sys_user_role (
    user_id INTEGER NOT NULL,
    role_id INTEGER NOT NULL,
    PRIMARY KEY (user_id, role_id)
);

-- 权限表
CREATE TABLE IF NOT EXISTS sys_permission (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    permission_code VARCHAR(100) NOT NULL UNIQUE,
    permission_name VARCHAR(100) NOT NULL,
    resource_type VARCHAR(20) DEFAULT 'menu',
    url VARCHAR(200),
    parent_id INTEGER DEFAULT 0,
    sort INTEGER DEFAULT 0,
    status INTEGER DEFAULT 1,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 角色权限关联表
CREATE TABLE IF NOT EXISTS sys_role_permission (
    role_id INTEGER NOT NULL,
    permission_id INTEGER NOT NULL,
    PRIMARY KEY (role_id, permission_id)
);

-- 无人机信息表
CREATE TABLE IF NOT EXISTS drone_info (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    drone_sn VARCHAR(50) NOT NULL UNIQUE,
    drone_name VARCHAR(100) NOT NULL,
    drone_type VARCHAR(50),
    manufacturer VARCHAR(100),
    model VARCHAR(50),
    weight DECIMAL(10,2),
    wingspan DECIMAL(10,2),
    max_speed DECIMAL(10,2),
    max_altitude DECIMAL(10,2),
    max_flight_time DECIMAL(10,2),
    battery_capacity DECIMAL(10,2),
    camera_resolution VARCHAR(50),
    gps_enabled INTEGER DEFAULT 1,
    autonomous_flight INTEGER DEFAULT 0,
    status INTEGER DEFAULT 1,
    purchase_date TEXT,
    last_maintenance_date TEXT,
    next_maintenance_date TEXT,
    ai_generated_properties TEXT,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    create_by VARCHAR(50),
    update_by VARCHAR(50)
);

-- 无人机飞行记录表
CREATE TABLE IF NOT EXISTS drone_flight_record (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    drone_id INTEGER NOT NULL,
    flight_date TEXT NOT NULL,
    start_time TIMESTAMP,
    end_time TIMESTAMP,
    flight_duration INTEGER,
    flight_distance DECIMAL(10,2),
    max_altitude DECIMAL(10,2),
    avg_speed DECIMAL(10,2),
    start_location VARCHAR(200),
    end_location VARCHAR(200),
    weather_condition VARCHAR(100),
    pilot_name VARCHAR(50),
    flight_purpose VARCHAR(200),
    notes TEXT,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 创建索引
CREATE INDEX IF NOT EXISTS idx_drone_sn ON drone_info(drone_sn);
CREATE INDEX IF NOT EXISTS idx_drone_name ON drone_info(drone_name);
CREATE INDEX IF NOT EXISTS idx_drone_status ON drone_info(status);
CREATE INDEX IF NOT EXISTS idx_flight_drone_id ON drone_flight_record(drone_id);
CREATE INDEX IF NOT EXISTS idx_flight_date ON drone_flight_record(flight_date);

-- 初始化数据
INSERT OR IGNORE INTO sys_user (username, password, real_name, email, phone, status) VALUES
('admin', '123456', '系统管理员', 'admin@example.com', '13800138000', 1);

INSERT OR IGNORE INTO sys_role (role_name, role_desc) VALUES 
('admin', '系统管理员'),
('operator', '操作员'),
('viewer', '查看员');

INSERT OR IGNORE INTO sys_user_role (user_id, role_id) VALUES (1, 1);

INSERT OR IGNORE INTO sys_permission (permission_code, permission_name, resource_type, url, parent_id, sort) VALUES
('system:view', '系统查看', 'menu', '/system', 0, 100),
('drone:view', '无人机查看', 'menu', '/drone/list', 0, 200),
('drone:add', '无人机添加', 'button', '', 2, 201),
('drone:edit', '无人机编辑', 'button', '', 2, 202),
('drone:delete', '无人机删除', 'button', '', 2, 203),
('flight:view', '飞行记录查看', 'menu', '/flight/list', 0, 300),
('flight:add', '飞行记录添加', 'button', '', 6, 301),
('user:manage', '用户管理', 'menu', '/user/list', 0, 400);

INSERT OR IGNORE INTO sys_role_permission (role_id, permission_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6), (1, 7), (1, 8),
(2, 2), (2, 3), (2, 4), (2, 6), (2, 7),
(3, 2), (3, 6);