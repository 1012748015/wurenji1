-- 初始化无人机示例数据
INSERT OR IGNORE INTO drone_info (
    drone_sn, drone_name, drone_type, manufacturer, model, weight, wingspan, 
    max_speed, max_altitude, max_flight_time, battery_capacity, camera_resolution,
    gps_enabled, autonomous_flight, status, purchase_date, ai_generated_properties
) VALUES 
('DJI-001', '大疆 Phantom 4 Pro', '多旋翼', 'DJI', 'Phantom 4 Pro', 1.38, 0.35, 
72, 6000, 30, 5870, '20MP 1英寸 CMOS', 1, 1, 1, '2023-01-15',
'{"intelligent_features": ["避障系统", "视觉跟踪", "精准悬停"], "applications": ["航拍", "测绘", "巡检"], "ai_analysis": "适合专业航拍和工业应用"}'),

('DJI-002', '大疆 Mavic 3', '多旋翼', 'DJI', 'Mavic 3', 0.895, 0.347, 
68, 6000, 46, 5000, '4/3 CMOS 20MP', 1, 1, 1, '2023-03-20',
'{"intelligent_features": ["全向避障", "高级返航", "智能跟随"], "applications": ["影视制作", "旅行摄影", "快速部署"], "ai_analysis": "便携式专业航拍无人机"}'),

('AUTEL-001', '道通 EVO II Pro', '多旋翼', 'Autel Robotics', 'EVO II Pro', 1.19, 0.386, 
72, 8000, 40, 7100, '1英寸 CMOS 20MP', 1, 1, 1, '2023-02-10',
'{"intelligent_features": ["360度避障", "动态追踪", "夜景模式"], "applications": ["夜间作业", "搜救任务", "三维建模"], "ai_analysis": "适合夜间和复杂环境作业"}'),

('PARROT-001', '派诺特 Anafi USA', '多旋翼', 'Parrot', 'Anafi USA', 0.5, 0.26, 
55, 5000, 32, 3400, '32倍变焦 21MP', 1, 0, 1, '2023-04-05',
'{"intelligent_features": ["热成像", "变焦相机", "抗风能力"], "applications": ["公共安全", "基础设施检查", "应急响应"], "ai_analysis": "专业级公共安全无人机"}'),

('YUNEEC-001', '昊翔 H520', '多旋翼', 'Yuneec', 'H520', 1.8, 0.5, 
65, 5000, 25, 9000, 'E90 20MP', 1, 1, 1, '2023-05-12',
'{"intelligent_features": ["六旋翼冗余", "RTK定位", "数据链路"], "applications": ["精准农业", "电力巡检", "测绘测量"], "ai_analysis": "工业级专业应用无人机"}');

-- 初始化飞行记录示例数据
INSERT OR IGNORE INTO drone_flight_record (
    drone_id, flight_date, start_time, end_time, flight_duration, 
    flight_distance, max_altitude, avg_speed, start_location, end_location,
    weather_condition, pilot_name, flight_purpose
) VALUES 
(1, '2023-06-01', '2023-06-01 09:00:00', '2023-06-01 09:25:00', 25, 
5.2, 120, 12.5, '北京市朝阳区', '北京市朝阳区',
'晴朗，微风', '张三', '城市航拍测试'),

(1, '2023-06-05', '2023-06-05 14:30:00', '2023-06-05 15:10:00', 40, 
8.5, 200, 12.8, '北京市海淀区', '北京市海淀区',
'多云，东南风2级', '李四', '建筑工地巡检'),

(2, '2023-06-10', '2023-06-10 10:00:00', '2023-06-10 10:40:00', 40, 
10.3, 150, 15.5, '上海市浦东新区', '上海市浦东新区',
'晴朗，无风', '王五', '影视拍摄'),

(3, '2023-06-15', '2023-06-15 20:00:00', '2023-06-15 20:35:00', 35, 
6.8, 100, 11.7, '广州市天河区', '广州市天河区',
'夜间，晴朗', '赵六', '夜间搜救演练'),

(4, '2023-06-20', '2023-06-20 13:00:00', '2023-06-20 13:25:00', 25, 
4.5, 80, 10.8, '深圳市南山区', '深圳市南山区',
'阴天，微风', '孙七', '电力线路检查');