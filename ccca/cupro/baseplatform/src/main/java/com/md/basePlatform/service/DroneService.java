package com.md.basePlatform.service;

/**
 * 无人机服务接口
 */
import com.md.basePlatform.common.PageResult;
import com.md.basePlatform.domain.Drone;
import com.md.basePlatform.domain.DroneQuery;
import com.md.basePlatform.domain.DroneVO;

public interface DroneService {
    
    /**
     * 新增无人机
     */
    Long addDrone(Drone drone);
    
    /**
     * 删除无人机
     */
    Boolean deleteDrone(Long id);
    
    /**
     * 更新无人机信息
     */
    Boolean updateDrone(Drone drone);
    
    /**
     * 根据ID查询无人机
     */
    DroneVO getDroneById(Long id);
    
    /**
     * 分页查询无人机列表
     */
    PageResult<DroneVO> listDrones(DroneQuery query);
}
