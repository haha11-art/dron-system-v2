<template>
  <!-- 
    无人机管理页面 - 主界面
    
    功能模块：
    1. 顶部导航栏：显示系统名称和用户信息
    2. 搜索区域：多条件筛选 + 新增按钮
    3. 数据表格：展示无人机列表
    4. 分页控件：翻页功能
    5. 模态框：新增/编辑表单
  -->
  <div class="container-fluid mt-4">
    <!-- 顶部导航栏 -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
      <a class="navbar-brand" href="#">无人机信息管理系统</a>
      <div class="ml-auto">
        <!-- 显示当前登录用户名，从localStorage获取 -->
        <span class="navbar-text text-white mr-3">
          欢迎，{{ username }}
        </span>
        <!-- 登出按钮，点击调用handleLogout方法 -->
        <button @click="handleLogout" class="btn btn-outline-light btn-sm">登出</button>
      </div>
    </nav>
    
    <h2 class="mb-4">无人机管理</h2>
    
    <!-- 搜索区域 -->
    <div class="card mb-4">
      <div class="card-body">
        <!-- @submit.prevent 阻止表单默认提交行为，改为执行handleSearch方法 -->
        <form @submit.prevent="handleSearch" class="row">
          <!-- v-model 双向绑定：输入框的值与searchForm.model同步 -->
          <div class="col-md-3">
            <input v-model="searchForm.model" type="text" class="form-control" placeholder="型号">
          </div>
          <div class="col-md-3">
            <input v-model="searchForm.serialNumber" type="text" class="form-control" placeholder="序列号">
          </div>
          <div class="col-md-3">
            <!-- 下拉选择框，v-model绑定选中的值 -->
            <select v-model="searchForm.status" class="form-control">
              <option value="">全部状态</option>
              <option value="正常">正常</option>
              <option value="维修中">维修中</option>
              <option value="报废">报废</option>
              <option value="闲置">闲置</option>
            </select>
          </div>
          <div class="col-md-3">
            <!-- 查询按钮：触发搜索 -->
            <button type="submit" class="btn btn-primary mr-2">查询</button>
            <!-- 重置按钮：清空搜索条件 -->
            <button type="button" @click="handleReset" class="btn btn-secondary mr-2">重置</button>
            <!-- 新增按钮：打开新增模态框 -->
            <button type="button" @click="showAddModal" class="btn btn-success">新增</button>
          </div>
        </form>
      </div>
    </div>

    <!-- 数据表格 -->
    <div class="card">
      <div class="card-body">
        <table class="table table-striped table-hover">
          <thead class="thead-dark">
            <tr>
              <th>ID</th>
              <th>无人机编号</th>
              <th>型号</th>
              <th>序列号</th>
              <th>制造商</th>
              <th>状态</th>
              <th>负责人</th>
              <th>购买日期</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <!-- 
              v-for 循环渲染：遍历droneList数组，为每个元素生成一行
              :key 唯一标识：帮助Vue高效更新DOM，必须唯一
            -->
            <tr v-for="drone in droneList" :key="drone.id">
              <td>{{ drone.id }}</td>
              <td>{{ drone.droneCode }}</td>
              <td>{{ drone.model }}</td>
              <td>{{ drone.serialNumber }}</td>
              <td>{{ drone.manufacturer || '-' }}</td>  <!-- 如果为空显示'-' -->
              <td>
                <!-- 动态绑定class：根据状态显示不同颜色 -->
                <span :class="getStatusClass(drone.status)">{{ drone.status }}</span>
              </td>
              <td>{{ drone.responsiblePerson || '-' }}</td>
              <td>{{ drone.purchaseDate || '-' }}</td>
              <td>
                <!-- 编辑按钮：传入当前drone对象 -->
                <button @click="showEditModal(drone)" class="btn btn-sm btn-primary mr-1">编辑</button>
                <!-- 删除按钮：传入当前drone的ID -->
                <button @click="handleDelete(drone.id)" class="btn btn-sm btn-danger">删除</button>
              </td>
            </tr>
            <!-- 如果没有数据，显示提示 -->
            <tr v-if="droneList.length === 0">
              <td colspan="8" class="text-center">暂无数据</td>
            </tr>
          </tbody>
        </table>

        <!-- 分页控件 -->
        <nav v-if="pagination.total > 0" class="mt-3">
          <ul class="pagination justify-content-center">
            <!-- 上一页按钮，如果是第一页则禁用 -->
            <li class="page-item" :class="{ disabled: pagination.current === 1 }">
              <a class="page-link" href="#" @click.prevent="handlePageChange(pagination.current - 1)">上一页</a>
            </li>
            <!-- 显示当前页/总页数/总记录数 -->
            <li class="page-item disabled">
              <span class="page-link">第 {{ pagination.current }} / {{ pagination.pages }} 页 (共 {{ pagination.total }} 条)</span>
            </li>
            <!-- 下一页按钮，如果是最后一页则禁用 -->
            <li class="page-item" :class="{ disabled: pagination.current === pagination.pages }">
              <a class="page-link" href="#" @click.prevent="handlePageChange(pagination.current + 1)">下一页</a>
            </li>
          </ul>
        </nav>
      </div>
    </div>

    <!-- 
      新增/编辑模态框
      v-if 控制显示/隐藏：showModal为true时显示
      使用半透明背景遮罩层
    -->
    <div v-if="showModal" class="modal fade show d-block" tabindex="-1" style="background: rgba(0,0,0,0.5)">
      <div class="modal-dialog modal-lg">
        <div class="modal-content">
          <div class="modal-header">
            <!-- 根据isEdit显示不同标题 -->
            <h5 class="modal-title">{{ isEdit ? '编辑无人机' : '新增无人机' }}</h5>
            <!-- 关闭按钮 -->
            <button type="button" class="close" @click="closeModal">
              <span>&times;</span>
            </button>
          </div>
          <div class="modal-body">
            <form @submit.prevent="handleSubmit">
              <!-- 表单行：两列布局 -->
              <div class="form-row">
                <div class="form-group col-md-6">
                  <label>型号 <span class="text-danger">*</span></label>  <!-- *表示必填 -->
                  <input v-model="formData.model" type="text" class="form-control" required>
                </div>
                <div class="form-group col-md-6">
                  <label>序列号 <span class="text-danger">*</span></label>
                  <input v-model="formData.serialNumber" type="text" class="form-control" required>
                </div>
              </div>
              <div class="form-row">
                <div class="form-group col-md-6">
                  <label>制造商</label>
                  <input v-model="formData.manufacturer" type="text" class="form-control">
                </div>
                <div class="form-group col-md-6">
                  <label>购买日期</label>
                  <input v-model="formData.purchaseDate" type="date" class="form-control">
                </div>
              </div>
              <div class="form-row">
                <div class="form-group col-md-6">
                  <label>购买价格</label>
                  <!-- v-model.number 自动转换为数字类型 -->
                  <input v-model.number="formData.purchasePrice" type="number" step="0.01" class="form-control">
                </div>
                <div class="form-group col-md-6">
                  <label>状态</label>
                  <select v-model="formData.status" class="form-control">
                    <option value="正常">正常</option>
                    <option value="维修中">维修中</option>
                    <option value="报废">报废</option>
                    <option value="闲置">闲置</option>
                  </select>
                </div>
              </div>
              <div class="form-row">
                <div class="form-group col-md-6">
                  <label>最大飞行时间(分钟)</label>
                  <input v-model.number="formData.maxFlightTime" type="number" class="form-control">
                </div>
                <div class="form-group col-md-6">
                  <label>最大飞行距离(米)</label>
                  <input v-model.number="formData.maxFlightDistance" type="number" class="form-control">
                </div>
              </div>
              <div class="form-row">
                <div class="form-group col-md-6">
                  <label>存放位置</label>
                  <input v-model="formData.storageLocation" type="text" class="form-control">
                </div>
                <div class="form-group col-md-6">
                  <label>负责人</label>
                  <input v-model="formData.responsiblePerson" type="text" class="form-control">
                </div>
              </div>
              <div class="form-group">
                <label>备注</label>
                <textarea v-model="formData.remark" class="form-control" rows="3"></textarea>
              </div>
            </form>
          </div>
          <div class="modal-footer">
            <button type="button" class="btn btn-secondary" @click="closeModal">取消</button>
            <button type="button" class="btn btn-primary" @click="handleSubmit">保存</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
// 导入API函数：从drone.js中导入所有需要的接口方法
import { getDroneList, addDrone, updateDrone, deleteDrone } from '@/api/drone'

export default {
  name: 'DroneManagement',  // 组件名称，用于调试和递归调用
  
  /**
   * data() 返回组件的响应式数据
   * Vue会自动追踪这些数据的变化，并更新视图
   */
  data() {
    return {
      // 从localStorage获取用户名，如果没有则显示“用户”
      username: localStorage.getItem('username') || '用户',
      
      // 搜索表单数据
      searchForm: {
        model: '',           // 型号关键字
        serialNumber: '',    // 序列号关键字
        status: '',          // 状态筛选
        current: 1,          // 当前页码
        size: 10             // 每页条数
      },
      
      // 无人机列表数据
      droneList: [],
      
      // 分页信息
      pagination: {
        total: 0,     // 总记录数
        pages: 0,     // 总页数
        current: 1,   // 当前页
        size: 10      // 每页条数
      },
      
      // 模态框控制
      showModal: false,  // 是否显示模态框
      isEdit: false,     // 是否为编辑模式（false为新增）
      formData: {}       // 表单数据对象
    }
  },
  
  /**
   * created() 生命周期钩子
   * 组件创建完成后立即执行，此时可以访问data中的数据
   * 通常在这里发起初始数据请求
   */
  created() {
    this.loadDroneList()  // 页面加载时获取无人机列表
  },
  
  /**
   * methods 定义组件的方法
   * 这些方法可以在模板中通过 @click 等事件调用
   */
  methods: {
    /**
     * 加载无人机列表数据
     * async/await 处理异步请求，使代码更易读
     */
    async loadDroneList() {
      try {
        // 调用API获取数据，传入搜索条件
        const res = await getDroneList(this.searchForm)
        // res.data 结构：{ total: 总数, records: 数据列表, current: 当前页, size: 每页条数 }
        this.droneList = res.data.records  // 更新列表数据
        
        // 更新分页信息
        this.pagination = {
          total: res.data.total,
          pages: res.data.pages,
          current: res.data.current,
          size: res.data.size
        }
      } catch (error) {
        console.error('加载数据失败:', error)
      }
    },
    
    /**
     * 处理搜索
     * 重置到第一页，重新加载数据
     */
    handleSearch() {
      this.searchForm.current = 1  // 搜索时回到第一页
      this.loadDroneList()
    },
    
    /**
     * 重置搜索条件
     * 清空所有搜索字段，重新加载全部数据
     */
    handleReset() {
      this.searchForm = {
        model: '',
        serialNumber: '',
        status: '',
        current: 1,
        size: 10
      }
      this.loadDroneList()
    },
    
    /**
     * 处理分页切换
     * @param page 要跳转的页码
     */
    handlePageChange(page) {
      // 边界检查：防止超出页码范围
      if (page < 1 || page > this.pagination.pages) return
      this.searchForm.current = page  // 更新当前页
      this.loadDroneList()  // 重新加载数据
    },
    
    /**
     * 显示新增模态框
     * 清空表单数据，设置为新增模式
     */
    showAddModal() {
      this.isEdit = false  // 设置为新增模式
      // 初始化表单数据，设置默认值
      this.formData = {
        model: '',
        serialNumber: '',
        manufacturer: '',
        purchaseDate: '',
        purchasePrice: null,
        status: '正常',  // 默认状态为“正常”
        maxFlightTime: null,
        maxFlightDistance: null,
        storageLocation: '',
        responsiblePerson: '',
        remark: ''
      }
      this.showModal = true  // 显示模态框
    },
    
    /**
     * 显示编辑模态框
     * 将选中行的数据填充到表单中
     * @param drone 要编辑的无人机对象
     */
    showEditModal(drone) {
      this.isEdit = true  // 设置为编辑模式
      this.formData = { ...drone }  // 使用展开运算符复制对象（避免引用问题）
      this.showModal = true  // 显示模态框
    },
    
    /**
     * 关闭模态框
     * 隐藏模态框，清空表单数据
     */
    closeModal() {
      this.showModal = false
      this.formData = {}
    },
    
    /**
     * 提交表单（新增或更新）
     * 根据isEdit判断是新增还是更新操作
     */
    async handleSubmit() {
      try {
        if (this.isEdit) {
          // 编辑模式：调用更新API
          await updateDrone(this.formData.id, this.formData)
          alert('更新成功')
        } else {
          // 新增模式：调用新增API
          await addDrone(this.formData)
          alert('新增成功')
        }
        this.closeModal()  // 关闭模态框
        this.loadDroneList()  // 刷新列表
      } catch (error) {
        console.error('保存失败:', error)
      }
    },
    
    /**
     * 删除无人机
     * 先确认，再调用删除API
     * @param id 要删除的无人机ID
     */
    async handleDelete(id) {
      // 浏览器原生确认对话框
      if (!confirm('确定要删除这条记录吗？')) return
      
      try {
        await deleteDrone(id)  // 调用删除API
        alert('删除成功')
        this.loadDroneList()  // 刷新列表
      } catch (error) {
        console.error('删除失败:', error)
      }
    },
    
    /**
     * 根据状态返回对应的CSS类名
     * 用于显示不同颜色的标签
     * @param status 状态字符串
     * @return CSS类名
     */
    getStatusClass(status) {
      const classMap = {
        '正常': 'badge badge-success',      // 绿色
        '维修中': 'badge badge-warning',    // 黄色
        '报废': 'badge badge-danger',       // 红色
        '闲置': 'badge badge-secondary'     // 灰色
      }
      return classMap[status] || 'badge badge-info'  // 默认蓝色
    },
    
    /**
     * 处理登出
     * 清除本地存储的Token和用户信息，跳转到登录页
     */
    handleLogout() {
      // 清除 Token 和用户信息
      localStorage.removeItem('token')
      localStorage.removeItem('username')
      // 跳转到登录页
      this.$router.push('/login')  // $router是Vue Router提供的路由实例
    }
  }
}
</script>

<style scoped>
.badge {
  padding: 5px 10px;
}
</style>
