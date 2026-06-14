package com.example.drone.service;

import com.example.drone.entity.DroneFlightRecord;
import java.util.List;
import java.util.Map;

/**
 * 无人机飞行记录服务接口
 */
public interface DroneFlightRecordService {
    
    /**
     * 添加飞行记录
     */
    DroneFlightRecord addFlightRecord(DroneFlightRecord record);
    
    /**
     * 更新飞行记录
     */
    DroneFlightRecord updateFlightRecord(DroneFlightRecord record);
    
    /**
     * 删除飞行记录
     */
    boolean deleteFlightRecord(Integer id);
    
    /**
     * 根据ID获取飞行记录
     */
    DroneFlightRecord getFlightRecordById(Integer id);
    
    /**
     * 获取所有飞行记录
     */
    List<DroneFlightRecord> getAllFlightRecords();
    
    /**
     * 根据无人机ID获取飞行记录
     */
    List<DroneFlightRecord> getFlightRecordsByDroneId(Integer droneId);
    
    /**
     * 根据条件查询飞行记录
     */
    List<DroneFlightRecord> searchFlightRecords(Map<String, Object> condition);
    
    /**
     * 获取飞行记录统计信息
     */
    Map<String, Object> getFlightStatistics();
    
    /**
     * 获取无人机飞行统计
     */
    Map<String, Object> getDroneFlightStatistics(Integer droneId);
}