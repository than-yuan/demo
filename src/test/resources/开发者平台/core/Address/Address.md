================================================================================
                        Samsara Address API 详细文档
================================================================================

## 一、Address 是什么？

Address（地址）是 Samsara 平台中用于管理组织内物理位置和地理围栏（Geofence）的核心资源。
它主要用于车队管理、物流追踪和位置监控等场景。

**主要用途：**
- 定义车辆、司机或资产的目的地和停靠点
- 创建地理围栏用于自动化位置追踪和报警
- 用于 ELD（电子行车记录）报告
- 管理工作场所、仓库、客户地点等重要位置
- 支持位置相关的业务逻辑和报表生成

## 二、Address 的重要属性

### 必填属性：
1. **name** (string, 最大255字符)
   - 地址的名称
   - 示例: "Samsara HQ"

2. **formattedAddress** (string, 最大1024字符)
   - 完整的街道地址，可被 Google Maps 识别
   - 示例: "350 Rhode Island St, San Francisco, CA"

3. **geofence** (object)
   - 定义地址边界的地理围栏，可以是圆形或多边形（二选一）

   **圆形围栏 (circle):**
   - latitude (double): 纬度
   - longitude (double): 经度
   - radiusMeters (integer): 半径（米）

   **多边形围栏 (polygon):**
   - vertices (array): 顶点数组，至少3个，最多40个
     - 每个顶点包含 latitude 和 longitude

### 可选属性：
4. **id** (string)
   - 地址的唯一标识符（由 Samsara 生成）
   - 示例: "22408"

5. **latitude** (double)
   - 地址纬度，如果未提供会从 formattedAddress 自动解析
   - 示例: 37.765363

6. **longitude** (double)
   - 地址经度，如果未提供会从 formattedAddress 自动解析
   - 示例: -122.4029238

7. **notes** (string, 最大280字符)
   - 关于地址的备注信息
   - 示例: "Hours of operation: 8am - 6pm; Truck entrance on the Rhode Island street side."

8. **addressTypes** (array of strings)
   - 地址类型，用于 ELD 报告
   - 可选值: yard, shortHaul, workforceSite, riskZone, industrialSite,
     alertsOnly, agricultureSource, avoidanceZone, knownGPSJammingZone,
     authorizedZone, unauthorizedZone
9. **contacts** (array)
   - 关联的联系人信息
   - 包含: id, firstName, lastName

10. **tags** (array)
    - 关联的标签
    - 包含: id, name, parentTagId

11. **externalIds** (object)
    - 外部系统的 ID 映射
    - 示例: {"maintenanceId": "250020", "payrollId": "ABFS18600"}

12. **createdAtTime** (string, RFC 3339 格式)
    - 地址创建时间
    - 示例: "2019-05-18T20:27:35Z"

13. **geofence.settings** (object)
    - showAddresses (boolean): 是否在报告中显示底层地理围栏地址而非围栏名称

## 三、相关 API 接口

### 基础 URL:
- 全球: `https://api.samsara.com`
- 欧盟: `https://api.eu.samsara.com`
- 加拿大: `https://api.ca.samsara.com`

### 认证方式:
使用 Bearer Token 认证，在 HTTP Header 中添加：
```
Authorization: Bearer {access_token}
```

### 1. 创建地址 (Create Address)
**接口:** `POST /addresses`

**权限要求:** Write Addresses

**请求体示例:**
```json
{
  "name": "Samsara HQ",
  "formattedAddress": "350 Rhode Island St, San Francisco, CA",
  "geofence": {
    "circle": {
      "latitude": 37.765363,
      "longitude": -122.4029238,
      "radiusMeters": 25
    }
  },
  "addressTypes": ["yard"],
  "notes": "Hours of operation: 8am - 6pm"
}
```

**响应:** 返回创建的 Address 对象（包含生成的 ID）

---

### 2. 获取单个地址 (Get Address)
**接口:** `GET /addresses/{id}`

**权限要求:** Read Addresses

**路径参数:**
- id: 地址 ID（可以是 Samsara ID 或外部 ID，格式: `key:value`，如 `crmId:abc123`）

**响应:** 返回指定的 Address 对象

---

### 3. 列出所有地址 (List Addresses)
**接口:** `GET /addresses`

**权限要求:** Read Addresses

**查询参数:**
- limit (integer): 返回数量限制，默认和最大值为 512
- after (string): 分页游标，用于获取下一页
- tagIds (array): 按标签 ID 过滤
- parentTagIds (array): 按父标签 ID 过滤（包含所有子标签）
- createdAfterTime (string): 按创建时间过滤（RFC 3339 格式）

**响应:** 返回 Address 对象数组和分页信息

---

### 4. 更新地址 (Update Address)
**接口:** `PATCH /addresses/{id}`

**权限要求:** Write Addresses

**路径参数:**
- id: 地址 ID

**请求体:** 包含要更新的字段（部分更新）

**响应:** 返回更新后的 Address 对象

---

### 5. 删除地址 (Delete Address)
**接口:** `DELETE /addresses/{id}`

**权限要求:** Write Addresses

**路径参数:**
- id: 地址 ID

**响应:** 204 No Content（成功删除）

---

## 四、使用场景示例

### 场景 1: 创建仓库地址
用于标记公司仓库位置，设置地理围栏，当车辆进入或离开时触发事件。

### 场景 2: 客户送货地点
为客户地址创建 Address，用于路线规划和送货追踪。

### 场景 3: ELD 合规报告
使用 addressTypes 标记不同类型的位置（如 yard, shortHaul），用于生成符合法规的 ELD 报告。

### 场景 4: 风险区域监控
创建 riskZone 类型的地址，当车辆进入高风险区域时发送警报。

### 场景 5: 工作场所管理
标记员工工作地点（workforceSite），用于考勤和工时统计。

---

## 五、注意事项

1. **地理围栏限制:**
   - 圆形围栏必须指定 radiusMeters
   - 多边形围栏顶点数量: 3-40 个
   - 一个地址只能有一种围栏类型（圆形或多边形）

2. **地址解析:**
   - 如果未提供 latitude/longitude，系统会自动从 formattedAddress 解析
   - 建议提供准确的经纬度以确保位置精确

3. **外部 ID:**
   - 支持自定义外部 ID 映射，方便与其他系统集成
   - 可以使用外部 ID 作为路径参数（格式: `key:value`）

4. **分页:**
   - List 接口支持游标分页
   - 使用 after 参数获取下一页数据

5. **权限管理:**
   - 读取操作需要 "Read Addresses" 权限
   - 创建/更新/删除操作需要 "Write Addresses" 权限

---

## 六、API 版本信息

- API 版本: 2025-10-23
- OpenAPI 规范: 3.0.1
- 这是 Samsara 的新一代 API，部分旧版 API 仍在使用 `/v1/` 路径

================================================================================
                              文档生成时间: 2026-02-09
================================================================================
