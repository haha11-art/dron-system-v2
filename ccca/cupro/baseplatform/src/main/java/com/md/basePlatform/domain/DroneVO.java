package com.md.basePlatform.domain;

/**
 * 无人机视图对象（返回给前端）
 */
import java.io.Serializable;
import java.math.BigDecimal;

public class DroneVO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Long id;
    private String droneCode;
    private String model;
    private String serialNumber;
    private String manufacturer;
    private String purchaseDate;
    private BigDecimal purchasePrice;
    private Integer maxFlightTime;
    private Integer maxFlightDistance;
    private Integer maxFlightAltitude;
    private Integer maxPayload;
    private String cameraResolution;
    private Integer gpsEnabled;
    private String status;
    private String storageLocation;
    private String responsiblePerson;
    private String lastMaintenanceDate;
    private String remark;
    private String createTime;
    private String updateTime;
    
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
}
