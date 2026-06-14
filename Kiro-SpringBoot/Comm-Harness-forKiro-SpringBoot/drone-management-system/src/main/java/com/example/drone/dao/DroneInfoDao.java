package com.example.drone.dao;

import com.example.drone.entity.DroneInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 无人机信息数据访问接口
 */
@Mapper
public interface DroneInfoDao {
    
    /**
     * 插入无人机信息
     */
    int insert(DroneInfo droneInfo);
    
    /**
     * 更新无人机信息
     */
    int update(DroneInfo droneInfo);
    
    /**
     * 根据ID删除无人机信息
     */
    int deleteById(Integer id);
    
    /**
     * 根据ID查询无人机信息
     */
    DroneInfo selectById(Integer id);
    
    /**
     * 根据序列号查询无人机信息
     */
    DroneInfo selectByDroneSn(String droneSn);
    
    /**
     * 查询所有无人机信息
     */
    List<DroneInfo> selectAll();
    
    /**
     * 根据条件查询无人机信息
     */
    List<DroneInfo> selectByCondition(Map<String, Object> condition);
    
    /**
     * 统计无人机数量
     */
    int count();
    
    /**
     * 统计按状态分组的无人机数量
     */
    List<Map<String, Object>> countByStatus();
    
    /**
     * 检查序列号是否存在
     */
    int checkDroneSnExists(@Param("droneSn") String droneSn, @Param("excludeId") Integer excludeId);
}