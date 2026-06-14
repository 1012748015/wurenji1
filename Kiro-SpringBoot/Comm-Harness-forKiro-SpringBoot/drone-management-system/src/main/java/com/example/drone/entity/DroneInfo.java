package com.example.drone.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.math.BigDecimal;

/**
 * 无人机信息实体类
 */
public class DroneInfo {
    private Integer id;
    
    @NotBlank(message = "无人机序列号不能为空")
    @Size(max = 50, message = "无人机序列号长度不能超过50个字符")
    private String droneSn;
    
    @NotBlank(message = "无人机名称不能为空")
    @Size(max = 100, message = "无人机名称长度不能超过100个字符")
    private String droneName;
    
    @Size(max = 50, message = "无人机类型长度不能超过50个字符")
    private String droneType;
    
    @Size(max = 100, message = "制造商长度不能超过100个字符")
    private String manufacturer;
    
    @Size(max = 50, message = "型号长度不能超过50个字符")
    private String model;
    
    private BigDecimal weight;
    private BigDecimal wingspan;
    private BigDecimal maxSpeed;
    private BigDecimal maxAltitude;
    private BigDecimal maxFlightTime;
    private BigDecimal batteryCapacity;
    
    @Size(max = 50, message = "相机分辨率长度不能超过50个字符")
    private String cameraResolution;
    
    private Boolean gpsEnabled = true;
    private Boolean autonomousFlight = false;
    private Integer status = 1;
    private String purchaseDate;
    private String lastMaintenanceDate;
    private String nextMaintenanceDate;
    
    private String aiGeneratedProperties;
    private String createTime;
    private String updateTime;
    private String createBy;
    private String updateBy;
    
    // Getters and Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getDroneSn() {
        return droneSn;
    }
    
    public void setDroneSn(String droneSn) {
        this.droneSn = droneSn;
    }
    
    public String getDroneName() {
        return droneName;
    }
    
    public void setDroneName(String droneName) {
        this.droneName = droneName;
    }
    
    public String getDroneType() {
        return droneType;
    }
    
    public void setDroneType(String droneType) {
        this.droneType = droneType;
    }
    
    public String getManufacturer() {
        return manufacturer;
    }
    
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }
    
    public String getModel() {
        return model;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    public BigDecimal getWeight() {
        return weight;
    }
    
    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }
    
    public BigDecimal getWingspan() {
        return wingspan;
    }
    
    public void setWingspan(BigDecimal wingspan) {
        this.wingspan = wingspan;
    }
    
    public BigDecimal getMaxSpeed() {
        return maxSpeed;
    }
    
    public void setMaxSpeed(BigDecimal maxSpeed) {
        this.maxSpeed = maxSpeed;
    }
    
    public BigDecimal getMaxAltitude() {
        return maxAltitude;
    }
    
    public void setMaxAltitude(BigDecimal maxAltitude) {
        this.maxAltitude = maxAltitude;
    }
    
    public BigDecimal getMaxFlightTime() {
        return maxFlightTime;
    }
    
    public void setMaxFlightTime(BigDecimal maxFlightTime) {
        this.maxFlightTime = maxFlightTime;
    }
    
    public BigDecimal getBatteryCapacity() {
        return batteryCapacity;
    }
    
    public void setBatteryCapacity(BigDecimal batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }
    
    public String getCameraResolution() {
        return cameraResolution;
    }
    
    public void setCameraResolution(String cameraResolution) {
        this.cameraResolution = cameraResolution;
    }
    
    public Boolean getGpsEnabled() {
        return gpsEnabled;
    }
    
    public void setGpsEnabled(Boolean gpsEnabled) {
        this.gpsEnabled = gpsEnabled;
    }
    
    public Boolean getAutonomousFlight() {
        return autonomousFlight;
    }
    
    public void setAutonomousFlight(Boolean autonomousFlight) {
        this.autonomousFlight = autonomousFlight;
    }
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
    
    public String getPurchaseDate() {
        return purchaseDate;
    }
    
    public void setPurchaseDate(String purchaseDate) {
        this.purchaseDate = purchaseDate;
    }
    
    public String getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }
    
    public void setLastMaintenanceDate(String lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }
    
    public String getNextMaintenanceDate() {
        return nextMaintenanceDate;
    }
    
    public void setNextMaintenanceDate(String nextMaintenanceDate) {
        this.nextMaintenanceDate = nextMaintenanceDate;
    }
    
    public String getAiGeneratedProperties() {
        return aiGeneratedProperties;
    }
    
    public void setAiGeneratedProperties(String aiGeneratedProperties) {
        this.aiGeneratedProperties = aiGeneratedProperties;
    }
    
    public String getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
    
    public String getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }
    
    public String getCreateBy() {
        return createBy;
    }
    
    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }
    
    public String getUpdateBy() {
        return updateBy;
    }
    
    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }
    
    @Override
    public String toString() {
        return "DroneInfo{" +
                "id=" + id +
                ", droneSn='" + droneSn + '\'' +
                ", droneName='" + droneName + '\'' +
                ", droneType='" + droneType + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", model='" + model + '\'' +
                ", weight=" + weight +
                ", wingspan=" + wingspan +
                ", maxSpeed=" + maxSpeed +
                ", maxAltitude=" + maxAltitude +
                ", maxFlightTime=" + maxFlightTime +
                ", batteryCapacity=" + batteryCapacity +
                ", cameraResolution='" + cameraResolution + '\'' +
                ", gpsEnabled=" + gpsEnabled +
                ", autonomousFlight=" + autonomousFlight +
                ", status=" + status +
                ", purchaseDate='" + purchaseDate + '\'' +
                ", lastMaintenanceDate='" + lastMaintenanceDate + '\'' +
                ", nextMaintenanceDate='" + nextMaintenanceDate + '\'' +
                ", aiGeneratedProperties='" + aiGeneratedProperties + '\'' +
                ", createTime='" + createTime + '\'' +
                ", updateTime='" + updateTime + '\'' +
                ", createBy='" + createBy + '\'' +
                ", updateBy='" + updateBy + '\'' +
                '}';
    }
}