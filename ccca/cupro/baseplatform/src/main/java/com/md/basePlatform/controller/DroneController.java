package com.md.basePlatform.controller;

/**
 * 无人机管理控制器 - RESTful API接口层
 * 
 * 职责：
 * 1. 接收前端发送的HTTP请求
 * 2. 调用Service层处理业务逻辑
 * 3. 返回统一的JSON响应结果
 * 
 * URL路径：/api/v1/drones
 */
import com.md.basePlatform.common.PageResult;
import com.md.basePlatform.common.Result;
import com.md.basePlatform.domain.Drone;
import com.md.basePlatform.domain.DroneQuery;
import com.md.basePlatform.domain.DroneVO;
import com.md.basePlatform.service.DroneService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController  // 标识为REST控制器，所有方法返回值自动序列化为JSON
@RequestMapping("/api/v1/drones")  // 统一URL前缀，所有接口都以这个路径开头
public class DroneController {
    
    @Resource  // Spring依赖注入，自动查找DroneService的实现类
    private DroneService droneService;
    
    /**
     * 新增无人机
     * HTTP方法：POST
     * URL：/api/v1/drones
     * 请求体：Drone对象（JSON格式）
     * 响应：新创建的无人机ID
     * 
     * @param drone 前端传来的无人机数据，@Validated进行参数校验
     * @return 新增成功的提示和新记录的ID
     */
    @PostMapping  // 映射POST请求
    public Result<Long> addDrone(@Validated @RequestBody Drone drone) {
        Long id = droneService.addDrone(drone);  // 调用Service层执行业务逻辑
        return Result.success("新增成功", id);  // 返回统一格式的成功响应
    }
    
    /**
     * 删除无人机（逻辑删除）
     * HTTP方法：DELETE
     * URL：/api/v1/drones/{id}
     * 路径参数：id - 无人机ID
     * 响应：删除是否成功
     * 
     * @param id 要删除的无人机ID，从URL路径中获取
     * @return 删除成功的提示和操作结果
     * @PathVariable：获取URL 路径中的参数。
     */
    @DeleteMapping("/{id}")  // 映射DELETE请求，{id}是路径变量
    public Result<Boolean> deleteDrone(@PathVariable Long id) {
        Boolean result = droneService.deleteDrone(id);
        return Result.success("删除成功", result);
    }
    
    /**
     * 更新无人机信息
     * HTTP方法：PUT
     * URL：/api/v1/drones/{id}
     * 路径参数：id - 无人机ID
     * 请求体：Drone对象（包含更新后的数据）
     * 响应：更新是否成功
     * 
     * @param id 要更新的无人机ID
     * @param drone 前端传来的更新数据
     * @return 更新成功的提示和操作结果
     */
    @PutMapping("/{id}")  // 映射PUT请求
    public Result<Boolean> updateDrone(@PathVariable Long id, @Validated @RequestBody Drone drone) {
        drone.setId(id);  // 强制设置ID，防止前端传递错误的ID导致数据篡改
        Boolean result = droneService.updateDrone(drone);
        return Result.success("更新成功", result);
    }
    
    /**
     * 获取单个无人机详情
     * HTTP方法：GET
     * URL：/api/v1/drones/{id}
     * 路径参数：id - 无人机ID
     * 响应：无人机详细信息（VO对象）
     * 
     * @param id 要查询的无人机ID
     * @return 无人机详情数据
     */
    @GetMapping("/{id}")  // 映射GET请求
    public Result<DroneVO> getDrone(@PathVariable Long id) {
        DroneVO drone = droneService.getDroneById(id);
        return Result.success(drone);
    }
    
    /**
     * 分页查询无人机列表（支持多条件筛选）
     * HTTP方法：GET
     * URL：/api/v1/drones?model=Mavic&status=正常&current=1&size=10
     * 查询参数：
     *   - model: 型号（模糊查询）
     *   - serialNumber: 序列号（模糊查询）
     *   - status: 状态（精确查询）
     *   - current: 当前页码
     *   - size: 每页条数
     * 响应：分页结果（包含总记录数、当前页、数据列表等）
     * 
     * @param query 查询条件封装对象，Spring自动绑定请求参数
     * @return 分页数据结果
     */
    @GetMapping  // 映射GET请求到根路径
    public Result<PageResult<DroneVO>> listDrones(DroneQuery query) {
        PageResult<DroneVO> pageResult = droneService.listDrones(query);
        return Result.success(pageResult);
    }
}
