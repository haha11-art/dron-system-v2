package com.md.basePlatform.service.impl;

/**
 * 无人机服务实现类 - 业务逻辑层
 * 
 * 职责：
 * 1. 实现具体的业务逻辑
 * 2. 控制事务（保证数据一致性）
 * 3. 数据转换（Entity -> VO）
 * 4. 业务规则验证
 * 
 * @Service 注解让Spring自动扫描并管理这个Bean
 */
import com.md.basePlatform.common.PageResult;
import com.md.basePlatform.domain.Drone;
import com.md.basePlatform.domain.DroneQuery;
import com.md.basePlatform.domain.DroneVO;
import com.md.basePlatform.exception.BusinessException;
import com.md.basePlatform.repository.DroneMapper;
import com.md.basePlatform.service.DroneService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service  // 标识为服务层组件，Spring会自动创建并管理这个Bean的实例
public class DroneServiceImpl implements DroneService {
    
    @Resource  // 注入DroneMapper，用于数据库操作
    private DroneMapper droneMapper;
    
    /**
     * 新增无人机
     * 
     * 业务流程：
     * 1. 生成唯一的无人机编号
     * 2. 设置创建时间和更新时间
     * 3. 设置删除标记为0（未删除）
     * 4. 插入数据库
     * 5. 返回新生成的ID
     * 
     * @Transactional 确保如果插入失败，所有操作回滚
     * rollbackFor = Exception.class 表示任何异常都触发回滚
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long addDrone(Drone drone) {
        // 生成无人机唯一编号：DRN + 时间戳 + 4位随机字符
        drone.setDroneCode(generateDroneCode());
        // 设置创建和更新时间为当前时间
        drone.setCreateTime(java.time.LocalDateTime.now().toString());
        drone.setUpdateTime(java.time.LocalDateTime.now().toString());
        // 设置逻辑删除标记：0表示未删除
        drone.setDeleted(0);
        
        // 执行插入操作，MyBatis会自动将生成的ID回填到drone对象
        int result = droneMapper.insert(drone);
        if (result <= 0) {
            throw new BusinessException("新增无人机失败");  // 抛出异常触发事务回滚
        }
        
        return drone.getId();  // 返回新生成的主键ID
    }
    
    /**
     * 删除无人机（逻辑删除）
     * 
     * 业务流程：
     * 1. 先查询无人机是否存在
     * 2. 如果存在，将deleted字段更新为1
     * 3. 返回删除结果
     * 
     * 逻辑删除的好处：
     * - 数据不会真正从数据库消失，可以恢复
     * - 保留历史记录，便于审计
     * - 避免外键关联问题
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteDrone(Long id) {
        // 先查询确认无人机存在
        Drone drone = droneMapper.selectById(id);
        if (drone == null) {
            throw new BusinessException("无人机不存在");
        }
        
        // 执行逻辑删除（UPDATE sys_drone SET deleted = 1 WHERE id = ?）
        int result = droneMapper.deleteById(id);
        return result > 0;  // 返回是否删除成功
    }
    
    /**
     * 更新无人机信息
     * 
     * 业务流程：
     * 1. 验证无人机是否存在
     * 2. 更新修改时间
     * 3. 执行更新操作
     * 4. 返回更新结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateDrone(Drone drone) {
        // 检查要更新的记录是否存在
        Drone existDrone = droneMapper.selectById(drone.getId());
        if (existDrone == null) {
            throw new BusinessException("无人机不存在");
        }
        
        // 更新修改时间为当前时间
        drone.setUpdateTime(java.time.LocalDateTime.now().toString());
        // 执行更新操作
        int result = droneMapper.update(drone);
        return result > 0;
    }
    
    /**
     * 根据ID查询单个无人机详情
     * 
     * 业务流程：
     * 1. 从数据库查询无人机
     * 2. 验证是否存在
     * 3. 转换为VO对象（隐藏敏感字段）
     * 4. 返回VO对象
     */
    @Override
    public DroneVO getDroneById(Long id) {
        Drone drone = droneMapper.selectById(id);
        if (drone == null) {
            throw new BusinessException("无人机不存在");
        }
        
        return convertToVO(drone);  // 实体转VO
    }
    
    /**
     * 分页查询无人机列表（支持多条件动态查询）
     * 
     * 业务流程：
     * 1. 查询当前页的数据列表
     * 2. 查询符合条件的总记录数
     * 3. 将所有Drone实体转换为DroneVO
     * 4. 封装成分页结果对象返回
     * 
     * 支持的查询条件：
     * - model: 型号（模糊查询）
     * - serialNumber: 序列号（模糊查询）
     * - status: 状态（精确匹配）
     * - manufacturer: 制造商（模糊查询）
     */
    @Override
    public PageResult<DroneVO> listDrones(DroneQuery query) {
        // 查询当前页的数据列表
        List<Drone> drones = droneMapper.selectPage(query);
        // 查询符合条件的总记录数（用于计算总页数）
        Long total = droneMapper.selectCount(query);
        
        // 使用Java Stream API将所有Drone实体转换为DroneVO
        // map(this::convertToVO) 对每个元素调用convertToVO方法
        // collect(Collectors.toList()) 将结果收集为List
        List<DroneVO> voList = drones.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        
        // 返回分页结果：总数、当前页、每页大小、数据列表
        return new PageResult<>(total, query.getCurrent(), query.getSize(), voList);
    }
    
    /**
     * 生成唯一的无人机编号
     * 格式：DRN + 时间戳（毫秒） + 4位随机大写字母
     * 例如：DRN1704067200000A3F9
     * 
     * 使用时间戳保证递增性，随机数保证唯一性
     */
    private String generateDroneCode() {
        return "DRN" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }
    
    /**
     * 实体对象转换为VO对象
     * 
     * VO（View Object）的作用：
     * 1. 隐藏敏感字段（如deleted、createBy等）
     * 2. 格式化数据（如日期格式化）
     * 3. 解耦数据库结构和API响应
     * 
     * BeanUtils.copyProperties 自动复制同名同类型的属性
     */
    private DroneVO convertToVO(Drone drone) {
        DroneVO vo = new DroneVO();
        BeanUtils.copyProperties(drone, vo);  // 自动复制属性
        return vo;
    }
}
