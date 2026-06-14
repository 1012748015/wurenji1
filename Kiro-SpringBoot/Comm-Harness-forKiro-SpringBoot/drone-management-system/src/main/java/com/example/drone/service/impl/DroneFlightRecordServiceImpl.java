package com.example.drone.service.impl;

import com.example.drone.dao.DroneFlightRecordDao;
import com.example.drone.entity.DroneFlightRecord;
import com.example.drone.service.DroneFlightRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 无人机飞行记录服务实现类
 */
@Service
@Transactional
public class DroneFlightRecordServiceImpl implements DroneFlightRecordService {
    
    @Autowired
    private DroneFlightRecordDao flightRecordDao;
    
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    @Override
    public DroneFlightRecord addFlightRecord(DroneFlightRecord record) {
        // 验证无人机ID是否存在
        if (record.getDroneId() == null) {
            throw new RuntimeException("无人机ID不能为空");
        }
        
        // 设置创建时间
        record.setCreateTime(LocalDateTime.now().format(DATE_TIME_FORMATTER));
        
        // 计算飞行时长（如果提供了开始和结束时间）
        if (record.getStartTime() != null && record.getEndTime() != null) {
            try {
                LocalDateTime start = LocalDateTime.parse(record.getStartTime(), DATE_TIME_FORMATTER);
                LocalDateTime end = LocalDateTime.parse(record.getEndTime(), DATE_TIME_FORMATTER);
                long duration = java.time.Duration.between(start, end).toMinutes();
                record.setFlightDuration((int) duration);
            } catch (Exception e) {
                // 如果解析失败，不设置飞行时长
                record.setFlightDuration(null);
            }
        }
        
        // 插入数据
        flightRecordDao.insert(record);
        
        return getFlightRecordById(record.getId());
    }
    
    @Override
    public DroneFlightRecord updateFlightRecord(DroneFlightRecord record) {
        // 验证无人机ID是否存在
        if (record.getDroneId() == null) {
            throw new RuntimeException("无人机ID不能为空");
        }
        
        // 计算飞行时长（如果提供了开始和结束时间）
        if (record.getStartTime() != null && record.getEndTime() != null) {
            try {
                LocalDateTime start = LocalDateTime.parse(record.getStartTime(), DATE_TIME_FORMATTER);
                LocalDateTime end = LocalDateTime.parse(record.getEndTime(), DATE_TIME_FORMATTER);
                long duration = java.time.Duration.between(start, end).toMinutes();
                record.setFlightDuration((int) duration);
            } catch (Exception e) {
                // 如果解析失败，不设置飞行时长
                record.setFlightDuration(null);
            }
        }
        
        // 更新数据
        flightRecordDao.update(record);
        
        return getFlightRecordById(record.getId());
    }
    
    @Override
    public boolean deleteFlightRecord(Integer id) {
        int result = flightRecordDao.deleteById(id);
        return result > 0;
    }
    
    @Override
    public DroneFlightRecord getFlightRecordById(Integer id) {
        return flightRecordDao.selectById(id);
    }
    
    @Override
    public List<DroneFlightRecord> getAllFlightRecords() {
        return flightRecordDao.selectAll();
    }
    
    @Override
    public List<DroneFlightRecord> getFlightRecordsByDroneId(Integer droneId) {
        return flightRecordDao.selectByDroneId(droneId);
    }
    
    @Override
    public List<DroneFlightRecord> searchFlightRecords(Map<String, Object> condition) {
        return flightRecordDao.selectByCondition(condition);
    }
    
    @Override
    public Map<String, Object> getFlightStatistics() {
        Map<String, Object> statistics = new HashMap<>();
        
        // 总飞行次数
        statistics.put("totalFlights", flightRecordDao.count());
        
        // 无人机飞行次数排名
        statistics.put("droneFlightRanking", flightRecordDao.countFlightsByDrone());
        
        // 月度飞行统计
        statistics.put("monthlyFlights", flightRecordDao.countFlightsByMonth());
        
        return statistics;
    }
    
    @Override
    public Map<String, Object> getDroneFlightStatistics(Integer droneId) {
        Map<String, Object> statistics = new HashMap<>();
        
        // 获取该无人机的所有飞行记录
        List<DroneFlightRecord> records = getFlightRecordsByDroneId(droneId);
        
        // 统计信息
        statistics.put("totalFlights", records.size());
        
        // 计算总飞行时长
        int totalDuration = 0;
        double totalDistance = 0.0;
        double maxAltitude = 0.0;
        
        for (DroneFlightRecord record : records) {
            if (record.getFlightDuration() != null) {
                totalDuration += record.getFlightDuration();
            }
            if (record.getFlightDistance() != null) {
                totalDistance += record.getFlightDistance().doubleValue();
            }
            if (record.getMaxAltitude() != null && record.getMaxAltitude().doubleValue() > maxAltitude) {
                maxAltitude = record.getMaxAltitude().doubleValue();
            }
        }
        
        statistics.put("totalFlightDuration", totalDuration);
        statistics.put("totalFlightDistance", totalDistance);
        statistics.put("maxAltitude", maxAltitude);
        statistics.put("averageFlightDuration", records.size() > 0 ? totalDuration / records.size() : 0);
        statistics.put("averageFlightDistance", records.size() > 0 ? totalDistance / records.size() : 0);
        
        return statistics;
    }
}