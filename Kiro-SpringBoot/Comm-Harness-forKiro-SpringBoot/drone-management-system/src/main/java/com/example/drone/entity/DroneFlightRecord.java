package com.example.drone.entity;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * 无人机飞行记录实体类
 */
public class DroneFlightRecord {
    private Integer id;
    
    @NotNull(message = "无人机ID不能为空")
    private Integer droneId;
    
    @NotNull(message = "飞行日期不能为空")
    private String flightDate;
    
    private String startTime;
    private String endTime;
    private Integer flightDuration;
    private BigDecimal flightDistance;
    private BigDecimal maxAltitude;
    private BigDecimal avgSpeed;
    
    private String startLocation;
    private String endLocation;
    private String weatherCondition;
    private String pilotName;
    private String flightPurpose;
    private String notes;
    private String createTime;
    
    // 关联的无人机信息
    private DroneInfo droneInfo;
    
    // Getters and Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public Integer getDroneId() {
        return droneId;
    }
    
    public void setDroneId(Integer droneId) {
        this.droneId = droneId;
    }
    
    public String getFlightDate() {
        return flightDate;
    }
    
    public void setFlightDate(String flightDate) {
        this.flightDate = flightDate;
    }
    
    public String getStartTime() {
        return startTime;
    }
    
    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }
    
    public String getEndTime() {
        return endTime;
    }
    
    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }
    
    public Integer getFlightDuration() {
        return flightDuration;
    }
    
    public void setFlightDuration(Integer flightDuration) {
        this.flightDuration = flightDuration;
    }
    
    public BigDecimal getFlightDistance() {
        return flightDistance;
    }
    
    public void setFlightDistance(BigDecimal flightDistance) {
        this.flightDistance = flightDistance;
    }
    
    public BigDecimal getMaxAltitude() {
        return maxAltitude;
    }
    
    public void setMaxAltitude(BigDecimal maxAltitude) {
        this.maxAltitude = maxAltitude;
    }
    
    public BigDecimal getAvgSpeed() {
        return avgSpeed;
    }
    
    public void setAvgSpeed(BigDecimal avgSpeed) {
        this.avgSpeed = avgSpeed;
    }
    
    public String getStartLocation() {
        return startLocation;
    }
    
    public void setStartLocation(String startLocation) {
        this.startLocation = startLocation;
    }
    
    public String getEndLocation() {
        return endLocation;
    }
    
    public void setEndLocation(String endLocation) {
        this.endLocation = endLocation;
    }
    
    public String getWeatherCondition() {
        return weatherCondition;
    }
    
    public void setWeatherCondition(String weatherCondition) {
        this.weatherCondition = weatherCondition;
    }
    
    public String getPilotName() {
        return pilotName;
    }
    
    public void setPilotName(String pilotName) {
        this.pilotName = pilotName;
    }
    
    public String getFlightPurpose() {
        return flightPurpose;
    }
    
    public void setFlightPurpose(String flightPurpose) {
        this.flightPurpose = flightPurpose;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    public String getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
    
    public DroneInfo getDroneInfo() {
        return droneInfo;
    }
    
    public void setDroneInfo(DroneInfo droneInfo) {
        this.droneInfo = droneInfo;
    }
    
    @Override
    public String toString() {
        return "DroneFlightRecord{" +
                "id=" + id +
                ", droneId=" + droneId +
                ", flightDate='" + flightDate + '\'' +
                ", startTime='" + startTime + '\'' +
                ", endTime='" + endTime + '\'' +
                ", flightDuration=" + flightDuration +
                ", flightDistance=" + flightDistance +
                ", maxAltitude=" + maxAltitude +
                ", avgSpeed=" + avgSpeed +
                ", startLocation='" + startLocation + '\'' +
                ", endLocation='" + endLocation + '\'' +
                ", weatherCondition='" + weatherCondition + '\'' +
                ", pilotName='" + pilotName + '\'' +
                ", flightPurpose='" + flightPurpose + '\'' +
                ", notes='" + notes + '\'' +
                ", createTime='" + createTime + '\'' +
                '}';
    }
}