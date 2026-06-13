# 无人机管理API文档

## 基础信息

- **Base URL**: `/api/v1`
- **Content-Type**: `application/json`
- **字符编码**: `UTF-8`

## 通用说明

### 统一响应格式

所有API接口返回统一的JSON格式：

```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

**字段说明**：
- `code`: 状态码，200表示成功，其他表示失败
- `message`: 响应消息
- `data`: 响应数据

### 分页响应格式

列表查询接口返回分页数据：

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "total": 100,
    "pages": 10,
    "current": 1,
    "size": 10,
    "records": []
  }
}
```

**字段说明**：
- `total`: 总记录数
- `pages`: 总页数
- `current`: 当前页码
- `size`: 每页大小
- `records`: 当前页数据列表

### 错误码说明

| 错误码 | 说明 |
|--------|------|
| 200 | 成功 |
| 400 | 请求参数错误 |
| 401 | 未授权 |
| 403 | 禁止访问 |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

---

## API接口列表

### 1. 分页查询无人机列表

**接口地址**: `GET /api/v1/drones`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 | 示例 |
|--------|------|------|------|------|
| current | Integer | 否 | 页码，默认1 | 1 |
| size | Integer | 否 | 每页大小，默认10 | 10 |
| model | String | 否 | 型号（模糊查询） | Mavic |
| serialNumber | String | 否 | 序列号（模糊查询） | SN123 |
| status | String | 否 | 状态（精确匹配） | 正常 |
| manufacturer | String | 否 | 制造商（模糊查询） | DJI |

**请求示例**:
```
GET /api/v1/drones?current=1&size=10&model=Mavic&status=正常
```

**响应示例**:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "total": 25,
    "pages": 3,
    "current": 1,
    "size": 10,
    "records": [
      {
        "id": 1,
        "droneCode": "DRN1704067200000A1B2",
        "model": "DJI Mavic 3",
        "serialNumber": "SN123456789",
        "manufacturer": "DJI",
        "purchaseDate": "2024-01-15",
        "purchasePrice": 12999.00,
        "maxFlightTime": 46,
        "maxFlightDistance": 15000,
        "maxFlightAltitude": 6000,
        "maxPayload": 800,
        "cameraResolution": "2000万",
        "gpsEnabled": 1,
        "status": "正常",
        "storageLocation": "仓库A",
        "responsiblePerson": "张三",
        "lastMaintenanceDate": "2024-02-01",
        "remark": "主力航拍无人机",
        "createTime": "2024-01-15T10:30:00",
        "updateTime": "2024-02-01T14:20:00"
      }
    ]
  }
}
```

---

### 2. 获取单个无人机详情

**接口地址**: `GET /api/v1/drones/{id}`

**路径参数**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | Long | 是 | 无人机ID |

**请求示例**:
```
GET /api/v1/drones/1
```

**响应示例**:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "droneCode": "DRN1704067200000A1B2",
    "model": "DJI Mavic 3",
    "serialNumber": "SN123456789",
    "manufacturer": "DJI",
    "purchaseDate": "2024-01-15",
    "purchasePrice": 12999.00,
    "maxFlightTime": 46,
    "maxFlightDistance": 15000,
    "maxFlightAltitude": 6000,
    "maxPayload": 800,
    "cameraResolution": "2000万",
    "gpsEnabled": 1,
    "status": "正常",
    "storageLocation": "仓库A",
    "responsiblePerson": "张三",
    "lastMaintenanceDate": "2024-02-01",
    "remark": "主力航拍无人机",
    "createTime": "2024-01-15T10:30:00",
    "updateTime": "2024-02-01T14:20:00"
  }
}
```

---

### 3. 新增无人机

**接口地址**: `POST /api/v1/drones`

**请求头**:
```
Content-Type: application/json
```

**请求体**:

| 字段名 | 类型 | 必填 | 说明 | 示例 |
|--------|------|------|------|------|
| model | String | 是 | 型号名称 | DJI Mavic 3 |
| serialNumber | String | 是 | 序列号 | SN123456789 |
| manufacturer | String | 否 | 制造商 | DJI |
| purchaseDate | String | 否 | 购买日期（yyyy-MM-dd） | 2024-01-15 |
| purchasePrice | Number | 否 | 购买价格 | 12999.00 |
| maxFlightTime | Integer | 否 | 最大飞行时间(分钟) | 46 |
| maxFlightDistance | Integer | 否 | 最大飞行距离(米) | 15000 |
| maxFlightAltitude | Integer | 否 | 最大飞行高度(米) | 6000 |
| maxPayload | Integer | 否 | 最大载重(克) | 800 |
| cameraResolution | String | 否 | 摄像头分辨率 | 2000万 |
| gpsEnabled | Integer | 否 | GPS定位(0-否,1-是) | 1 |
| status | String | 否 | 状态 | 正常 |
| storageLocation | String | 否 | 存放位置 | 仓库A |
| responsiblePerson | String | 否 | 负责人 | 张三 |
| lastMaintenanceDate | String | 否 | 最后维护日期 | 2024-02-01 |
| remark | String | 否 | 备注 | 主力航拍无人机 |

**请求示例**:
```json
POST /api/v1/drones
{
  "model": "DJI Mavic 3",
  "serialNumber": "SN123456789",
  "manufacturer": "DJI",
  "purchaseDate": "2024-01-15",
  "purchasePrice": 12999.00,
  "maxFlightTime": 46,
  "maxFlightDistance": 15000,
  "status": "正常",
  "storageLocation": "仓库A",
  "responsiblePerson": "张三",
  "remark": "主力航拍无人机"
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "新增成功",
  "data": 1
}
```

---

### 4. 更新无人机信息

**接口地址**: `PUT /api/v1/drones/{id}`

**路径参数**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | Long | 是 | 无人机ID |

**请求头**:
```
Content-Type: application/json
```

**请求体**: 同新增接口

**请求示例**:
```json
PUT /api/v1/drones/1
{
  "id": 1,
  "model": "DJI Mavic 3 Pro",
  "serialNumber": "SN123456789",
  "manufacturer": "DJI",
  "purchaseDate": "2024-01-15",
  "purchasePrice": 15999.00,
  "maxFlightTime": 43,
  "maxFlightDistance": 15000,
  "status": "正常",
  "storageLocation": "仓库A",
  "responsiblePerson": "李四",
  "remark": "已升级版本"
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "更新成功",
  "data": true
}
```

---

### 5. 删除无人机

**接口地址**: `DELETE /api/v1/drones/{id}`

**路径参数**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | Long | 是 | 无人机ID |

**请求示例**:
```
DELETE /api/v1/drones/1
```

**响应示例**:
```json
{
  "code": 200,
  "message": "删除成功",
  "data": true
}
```

**说明**: 删除操作为逻辑删除，数据库中的记录不会真正删除，只是将`deleted`字段标记为1。

---

## 数据字典

### 无人机状态

| 值 | 说明 |
|----|------|
| 正常 | 正常使用中 |
| 维修中 | 正在维修保养 |
| 报废 | 已报废停用 |
| 闲置 | 暂时闲置 |

### GPS定位

| 值 | 说明 |
|----|------|
| 0 | 不支持GPS |
| 1 | 支持GPS |

---

## 注意事项

1. 所有日期格式统一使用 `yyyy-MM-dd`
2. 所有时间格式统一使用 ISO 8601 格式
3. 金额单位为元，保留两位小数
4. 距离单位为米
5. 高度单位为米
6. 重量单位为克
7. 时间单位为分钟
8. 无人机编号由系统自动生成，无需手动填写
9. 删除操作为逻辑删除，可恢复
10. 查询支持多条件组合筛选
