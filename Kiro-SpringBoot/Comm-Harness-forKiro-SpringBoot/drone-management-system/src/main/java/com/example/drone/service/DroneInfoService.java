package com.example.drone.service;

import com.example.drone.entity.DroneInfo;
import java.util.List;
import java.util.Map;

/**
 * 无人机信息服务接口
 */
public interface DroneInfoService {
    
    /**
     * 添加无人机信息
     */
    DroneInfo addDrone(DroneInfo droneInfo);
    
    /**
     * 更新无人机信息
     */
    DroneInfo updateDrone(DroneInfo droneInfo);
    
    /**
     * 删除无人机信息
     */
    boolean deleteDrone(Integer id);
    
    /**
     * 根据ID获取无人机信息
     */
    DroneInfo getDroneById(Integer id);
    
    /**
     * 根据序列号获取无人机信息
     */
    DroneInfo getDroneBySn(String droneSn);
    
    /**
     * 获取所有无人机信息
     */
    List<DroneInfo> getAllDrones();
    
    /**
     * 根据条件查询无人机信息
     */
    List<DroneInfo> searchDrones(Map<String, Object> condition);
    
    /**
     * 获取无人机统计信息
     */
    Map<String, Object> getDroneStatistics();
    
    /**
     * 生成AI无人机属性
     */
    String generateAiProperties(DroneInfo droneInfo);
    
    /**
     * 检查序列号是否可用
     */
    boolean isDroneSnAvailable(String droneSn, Integer excludeId);
}