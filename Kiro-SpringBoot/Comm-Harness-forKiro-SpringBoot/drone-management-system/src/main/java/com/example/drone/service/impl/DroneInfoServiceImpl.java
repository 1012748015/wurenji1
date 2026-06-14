package com.example.drone.service.impl;

import com.example.drone.dao.DroneInfoDao;
import com.example.drone.entity.DroneInfo;
import com.example.drone.service.DroneInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 无人机信息服务实现类
 */
@Service
@Transactional
public class DroneInfoServiceImpl implements DroneInfoService {

    @Autowired
    private DroneInfoDao droneInfoDao;

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public DroneInfo addDrone(DroneInfo droneInfo) {
        // 检查序列号是否已存在
        if (!isDroneSnAvailable(droneInfo.getDroneSn(), null)) {
            throw new RuntimeException("无人机序列号已存在: " + droneInfo.getDroneSn());
        }

        // 设置创建时间
        String now = LocalDateTime.now().format(DATE_TIME_FORMATTER);
        droneInfo.setCreateTime(now);
        droneInfo.setUpdateTime(now);

        // 生成AI属性
        String aiProperties = generateAiProperties(droneInfo);
        droneInfo.setAiGeneratedProperties(aiProperties);

        // 插入数据
        droneInfoDao.insert(droneInfo);

        return droneInfo;
    }

    @Override
    public DroneInfo updateDrone(DroneInfo droneInfo) {
        // 检查序列号是否可用（排除当前记录）
        if (!isDroneSnAvailable(droneInfo.getDroneSn(), droneInfo.getId())) {
            throw new RuntimeException("无人机序列号已存在: " + droneInfo.getDroneSn());
        }

        // 设置更新时间
        droneInfo.setUpdateTime(LocalDateTime.now().format(DATE_TIME_FORMATTER));

        // 更新数据
        droneInfoDao.update(droneInfo);

        return getDroneById(droneInfo.getId());
    }

    @Override
    public boolean deleteDrone(Integer id) {
        int result = droneInfoDao.deleteById(id);
        return result > 0;
    }

    @Override
    public DroneInfo getDroneById(Integer id) {
        return droneInfoDao.selectById(id);
    }

    @Override
    public DroneInfo getDroneBySn(String droneSn) {
        return droneInfoDao.selectByDroneSn(droneSn);
    }

    @Override
    public List<DroneInfo> getAllDrones() {
        return droneInfoDao.selectAll();
    }

    @Override
    public List<DroneInfo> searchDrones(Map<String, Object> condition) {
        return droneInfoDao.selectByCondition(condition);
    }

    @Override
    public Map<String, Object> getDroneStatistics() {
        Map<String, Object> statistics = new HashMap<>();

        // 总数量
        statistics.put("totalCount", droneInfoDao.count());

        // 按状态统计
        statistics.put("statusStats", droneInfoDao.countByStatus());

        // 按制造商统计
        // 这里可以添加更复杂的统计逻辑

        return statistics;
    }

    @Override
    public String generateAiProperties(DroneInfo droneInfo) {
        // 模拟AI生成无人机属性
        // 在实际项目中，这里可以调用AI API

        StringBuilder aiProperties = new StringBuilder();
        aiProperties.append("{");
        aiProperties.append("\"ai_analysis\": \"");

        // 根据无人机类型生成分析
        if (droneInfo.getDroneType() != null) {
            switch (droneInfo.getDroneType().toLowerCase()) {
                case "多旋翼":
                    aiProperties.append("多旋翼无人机，稳定性好，适合航拍和巡检任务");
                    break;
                case "固定翼":
                    aiProperties.append("固定翼无人机，续航能力强，适合大面积测绘和监测");
                    break;
                case "垂直起降":
                    aiProperties.append("垂直起降无人机，结合了多旋翼和固定翼的优点，适合复杂地形作业");
                    break;
                default:
                    aiProperties.append("通用型无人机，适用于多种应用场景");
            }
        } else {
            aiProperties.append("通用型无人机，适用于多种应用场景");
        }

        aiProperties.append("\", ");

        // 根据重量和翼展分析
        if (droneInfo.getWeight() != null && droneInfo.getWingspan() != null) {
            aiProperties.append("\"size_category\": \"");
            if (droneInfo.getWeight().doubleValue() < 1.0) {
                aiProperties.append("小型无人机，便携性好");
            } else if (droneInfo.getWeight().doubleValue() < 5.0) {
                aiProperties.append("中型无人机，平衡性能和便携性");
            } else {
                aiProperties.append("大型无人机，负载能力强，适合专业应用");
            }
            aiProperties.append("\", ");
        }

        // 根据最大飞行时间分析
        if (droneInfo.getMaxFlightTime() != null) {
            aiProperties.append("\"endurance_analysis\": \"");
            if (droneInfo.getMaxFlightTime().doubleValue() < 20) {
                aiProperties.append("短续航，适合短距离任务");
            } else if (droneInfo.getMaxFlightTime().doubleValue() < 40) {
                aiProperties.append("中等续航，适合常规作业");
            } else {
                aiProperties.append("长续航，适合长时间监测任务");
            }
            aiProperties.append("\", ");
        }

        // 推荐应用场景
        aiProperties.append("\"recommended_applications\": [");
        aiProperties.append("\"航拍摄影\", \"地理测绘\", \"农业监测\", \"基础设施巡检\"");

        // 如果有特殊功能，添加更多应用
        if (droneInfo.getAutonomousFlight() != null && droneInfo.getAutonomousFlight()) {
            aiProperties.append(", \"自主飞行任务\"");
        }
        if (droneInfo.getGpsEnabled() != null && droneInfo.getGpsEnabled()) {
            aiProperties.append(", \"精准定位作业\"");
        }

        aiProperties.append("]");
        aiProperties.append("}");

        return aiProperties.toString();
    }

    @Override
    public boolean isDroneSnAvailable(String droneSn, Integer excludeId) {
        int count = droneInfoDao.checkDroneSnExists(droneSn, excludeId);
        return count == 0;
    }
}