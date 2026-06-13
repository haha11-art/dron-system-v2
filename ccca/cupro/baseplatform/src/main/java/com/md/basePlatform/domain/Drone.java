package com.md.basePlatform.domain;

/**
 * 无人机实体类
 * 对应数据库表结构，传输数据
 */
import java.io.Serializable;
import java.math.BigDecimal;

public class Drone implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 无人机编号
     */
    private String droneCode;
    
    /**
     * 型号名称
     */
    private String model;
    
    /**
     * 序列号
     */
    private String serialNumber;
    
    /**
     * 制造商
     */
    private String manufacturer;
    
    /**
     * 购买日期
     */
    private String purchaseDate;
    
    /**
     * 购买价格
     */
    private BigDecimal purchasePrice;
    
    /**
     * 最大飞行时间(分钟)
     */
    private Integer maxFlightTime;
    
    /**
     * 最大飞行距离(米)
     */
    private Integer maxFlightDistance;
    
    /**
     * 最大飞行高度(米)
     */
    private Integer maxFlightAltitude;
    
    /**
     * 最大载重(克)
     */
    private Integer maxPayload;
    
    /**
     * 摄像头分辨率
     */
    private String cameraResolution;
    
    /**
     * GPS定位(0-否,1-是)
     */
    private Integer gpsEnabled;
    
    /**
     * 状态(正常/维修中/报废/闲置)
     */
    private String status;
    
    /**
     * 存放位置
     */
    private String storageLocation;
    
    /**
     * 负责人
     */
    private String responsiblePerson;
    
    /**
     * 最后维护日期
     */
    private String lastMaintenanceDate;
    
    /**
     * 备注
     */
    private String remark;
    
    /**
     * 创建时间
     */
    private String createTime;
    
    /**
     * 更新时间
     */
    private String updateTime;
    
    /**
     * 创建人
     */
    private String createBy;
    
    /**
     * 更新人
     */
    private String updateBy;
    
    /**
     * 删除标记(0-未删除,1-已删除)
     */
    private Integer deleted;
    
    // Getter and Setter methods
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDroneCode() { return droneCode; }
    public void setDroneCode(String droneCode) { this.droneCode = droneCode; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    public String getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(String purchaseDate) { this.purchaseDate = purchaseDate; }
    public BigDecimal getPurchasePrice() { return purchasePrice; }
    public void setPurchasePrice(BigDecimal purchasePrice) { this.purchasePrice = purchasePrice; }
    public Integer getMaxFlightTime() { return maxFlightTime; }
    public void setMaxFlightTime(Integer maxFlightTime) { this.maxFlightTime = maxFlightTime; }
    public Integer getMaxFlightDistance() { return maxFlightDistance; }
    public void setMaxFlightDistance(Integer maxFlightDistance) { this.maxFlightDistance = maxFlightDistance; }
    public Integer getMaxFlightAltitude() { return maxFlightAltitude; }
    public void setMaxFlightAltitude(Integer maxFlightAltitude) { this.maxFlightAltitude = maxFlightAltitude; }
    public Integer getMaxPayload() { return maxPayload; }
    public void setMaxPayload(Integer maxPayload) { this.maxPayload = maxPayload; }
    public String getCameraResolution() { return cameraResolution; }
    public void setCameraResolution(String cameraResolution) { this.cameraResolution = cameraResolution; }
    public Integer getGpsEnabled() { return gpsEnabled; }
    public void setGpsEnabled(Integer gpsEnabled) { this.gpsEnabled = gpsEnabled; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getStorageLocation() { return storageLocation; }
    public void setStorageLocation(String storageLocation) { this.storageLocation = storageLocation; }
    public String getResponsiblePerson() { return responsiblePerson; }
    public void setResponsiblePerson(String responsiblePerson) { this.responsiblePerson = responsiblePerson; }
    public String getLastMaintenanceDate() { return lastMaintenanceDate; }
    public void setLastMaintenanceDate(String lastMaintenanceDate) { this.lastMaintenanceDate = lastMaintenanceDate; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public String getCreateTime() { return createTime; }
    public void setCreateTime(String createTime) { this.createTime = createTime; }
    public String getUpdateTime() { return updateTime; }
    public void setUpdateTime(String updateTime) { this.updateTime = updateTime; }
    public String getCreateBy() { return createBy; }
    public void setCreateBy(String createBy) { this.createBy = createBy; }
    public String getUpdateBy() { return updateBy; }
    public void setUpdateBy(String updateBy) { this.updateBy = updateBy; }
    public Integer getDeleted() { return deleted; }
    public void setDeleted(Integer deleted) { this.deleted = deleted; }
}
