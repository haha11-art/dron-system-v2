package com.md.basePlatform.repository;

/**
 * 无人机Mapper接口 - 数据访问层（DAO）
 * 
 * 职责：
 * 1. 定义数据库操作方法
 * 2. MyBatis自动生成实现类
 * 3. 执行SQL语句，完成CRUD操作
 * 
 * @Mapper 注解让MyBatis扫描这个接口并创建代理对象
 */
import com.md.basePlatform.domain.Drone;
import com.md.basePlatform.domain.DroneQuery;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper  // MyBatis Mapper接口，Spring启动时会自动创建实现类的代理对象
public interface DroneMapper {
    
    /**
     * 插入无人机记录
     * 
     * SQL说明：
     * - INSERT INTO: 插入数据到sys_drone表
     * - VALUES: 对应字段的值，使用#{property}占位符（预编译，防止SQL注入）
     * - datetime('now', 'localtime'): SQLite函数，获取当前本地时间
     * - @Options(useGeneratedKeys=true): 返回数据库生成的自增ID
     * - keyProperty="id": 将生成的ID赋值给drone对象的id属性
     * 
     * @param drone 要插入的无人机对象
     * @return 影响的行数（成功为1，失败为0）
     */
    @Insert("INSERT INTO sys_drone(drone_code, model, serial_number, manufacturer, purchase_date, " +
            "purchase_price, max_flight_time, max_flight_distance, max_flight_altitude, max_payload, " +
            "camera_resolution, gps_enabled, status, storage_location, responsible_person, " +
            "last_maintenance_date, remark, create_time, update_time, create_by, update_by, deleted) " +
            "VALUES(#{droneCode}, #{model}, #{serialNumber}, #{manufacturer}, #{purchaseDate}, " +
            "#{purchasePrice}, #{maxFlightTime}, #{maxFlightDistance}, #{maxFlightAltitude}, #{maxPayload}, " +
            "#{cameraResolution}, #{gpsEnabled}, #{status}, #{storageLocation}, #{responsiblePerson}, " +
            "#{lastMaintenanceDate}, #{remark}, datetime('now', 'localtime'), datetime('now', 'localtime'), #{createBy}, #{updateBy}, 0)")
    @Options(useGeneratedKeys = true, keyProperty = "id")  // 返回自增主键
    int insert(Drone drone);
    
    /**
     * 根据ID逻辑删除无人机
     * 
     * SQL说明：
     * - UPDATE: 更新操作，不是DELETE
     * - SET deleted = 1: 将删除标记设为1（已删除）
     * - WHERE id = #{id}: 只更新指定ID的记录
     * 
     * 逻辑删除 vs 物理删除：
     * - 逻辑删除：标记deleted=1，数据仍在数据库中，可恢复
     * - 物理删除：DELETE FROM，数据永久消失，不可恢复
     * 
     * @param id 要删除的无人机ID
     * @return 影响的行数
     */
    @Update("UPDATE sys_drone SET deleted = 1, update_time = datetime('now', 'localtime') WHERE id = #{id}")
    int deleteById(Long id);
    
    /**
     * 更新无人机信息
     * 
     * SQL说明：
     * - 更新所有业务字段（除了ID和创建时间）
     * - 自动更新update_time为当前时间
     * - WHERE id = #{id}: 只更新指定ID的记录
     * 
     * @param drone 包含更新数据的无人机对象
     * @return 影响的行数
     */
    @Update("UPDATE sys_drone SET model = #{model}, serial_number = #{serialNumber}, " +
            "manufacturer = #{manufacturer}, purchase_date = #{purchaseDate}, purchase_price = #{purchasePrice}, " +
            "max_flight_time = #{maxFlightTime}, max_flight_distance = #{maxFlightDistance}, " +
            "max_flight_altitude = #{maxFlightAltitude}, max_payload = #{maxPayload}, " +
            "camera_resolution = #{cameraResolution}, gps_enabled = #{gpsEnabled}, status = #{status}, " +
            "storage_location = #{storageLocation}, responsible_person = #{responsiblePerson}, " +
            "last_maintenance_date = #{lastMaintenanceDate}, remark = #{remark}, " +
            "update_time = datetime('now', 'localtime'), update_by = #{updateBy} WHERE id = #{id}")
    int update(Drone drone);
    
    /**
     * 根据ID查询单个无人机
     * 
     * SQL说明：
     * - SELECT *: 查询所有字段
     * - WHERE id = #{id}: 按ID精确查询
     * - AND deleted = 0: 只查询未删除的记录
     * 
     * @param id 要查询的无人机ID
     * @return 无人机对象，如果不存在返回null
     */
    @Select("SELECT * FROM sys_drone WHERE id = #{id} AND deleted = 0")
    Drone selectById(Long id);
    
    /**
     * 分页查询无人机列表（动态SQL，在XML中实现）
     * 
     * 为什么这个方法用XML而不是注解？
     * - 需要动态拼接WHERE条件（根据传入的query参数）
     * - XML中的<if>标签可以方便地实现动态SQL
     * - 复杂SQL在XML中更易读和维护
     * 
     * @Param("query") 给参数起别名，在XML中通过#{query.xxx}引用
     * @return 无人机列表
     */
    List<Drone> selectPage(@Param("query") DroneQuery query);
    
    /**
     * 查询符合条件的总记录数（用于分页）
     * 
     * @Param("query") 查询条件对象
     * @return 总记录数
     */
    Long selectCount(@Param("query") DroneQuery query);
}
