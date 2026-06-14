package com.example.drone.dao;

import com.example.drone.entity.DroneFlightRecord;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

/**
 * 无人机飞行记录数据访问接口
 */
@Mapper
public interface DroneFlightRecordDao {
    
    /**
     * 插入飞行记录
     */
    int insert(DroneFlightRecord record);
    
    /**
     * 更新飞行记录
     */
    int update(DroneFlightRecord record);
    
    /**
     * 根据ID删除飞行记录
     */
    int deleteById(Integer id);
    
    /**
     * 根据无人机ID删除飞行记录
     */
    int deleteByDroneId(Integer droneId);
    
    /**
     * 根据ID查询飞行记录
     */
    DroneFlightRecord selectById(Integer id);
    
    /**
     * 查询所有飞行记录
     */
    List<DroneFlightRecord> selectAll();
    
    /**
     * 根据无人机ID查询飞行记录
     */
    List<DroneFlightRecord> selectByDroneId(Integer droneId);
    
    /**
     * 根据条件查询飞行记录
     */
    List<DroneFlightRecord> selectByCondition(Map<String, Object> condition);
    
    /**
     * 统计飞行记录数量
     */
    int count();
    
    /**
     * 统计无人机飞行次数
     */
    List<Map<String, Object>> countFlightsByDrone();
    
    /**
     * 统计月度飞行次数
     */
    List<Map<String, Object>> countFlightsByMonth();
}