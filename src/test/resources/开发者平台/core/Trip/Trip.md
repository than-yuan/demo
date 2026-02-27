# Trip API 文档总结

## 业务功能
用于追踪和查询车辆/资产的行程数据，支持车队管理、路线分析、燃油消耗统计等业务场景。

## API 端点

### 1. **Get Trips Stream** (新版 API)
- **路径**: `/trips/stream`
- **方法**: GET
- **限流**: 5 请求/秒
- **权限**: 需要 "Read Trips" 权限

### 2. **Get vehicle trips** (遗留 API)
- **路径**: `/v1/fleet/trips`
- **方法**: GET
- **状态**: Legacy API（旧版）

## 核心对象详解

### Trip 对象（新版 API）

**必需字段**:
- `asset` - 资产信息
  - `id`: 资产唯一ID
  - `name`: 资产名称（当 includeAsset=true 时返回）
  - `type`: 资产类型（uncategorized/trailer/equipment/unpowered/vehicle）
  - `vin`: 车辆识别码

- `completionStatus`: 行程状态
  - `inProgress`: 进行中
  - `completed`: 已完成

- `tripStartTime`: 行程开始时间（RFC 3339 格式 UTC）
- `createdAtTime`: 在系统中创建时间
- `updatedAtTime`: 最后更新时间
- `startLocation`: 起点位置信息

**可选字段**:
- `tripEndTime`: 行程结束时间
- `endLocation`: 终点位置信息

### Location 对象

```json
{
  "latitude": 37.7749,        // 纬度
  "longitude": 137.2719,      // 经度
  "headingDegrees": 120,      // 行驶方向（度）
  "accuracyMeters": 5.801,    // GPS精度（米）
  "address": {                // 地址信息
    "street": "Main Street",
    "streetNumber": "16",
    "city": "New York",
    "state": "New York",
    "postalCode": "10010",
    "country": "USA",
    "neighborhood": "Mission District",
    "pointOfInterest": "The Eiffel Tower"
  },
  "geofence": {               // 地理围栏（1000米范围内）
    "id": "12345",
    "externalIds": {}
  }
}
```

### Trip 对象（遗留 API）

**字段**:
- `driverId`: 司机ID
- `codriverIds`: 副驾驶ID列表
- `assetIds`: 关联资产ID列表
- `startMs` / `endMs`: 开始/结束时间（UNIX毫秒）
  - 进行中的行程 endMs = 9223372036854775807
- `startLocation` / `endLocation`: 起点/终点地址
- `startCoordinates` / `endCoordinates`: GPS坐标
- `startAddress` / `endAddress`: 地址对象（id, name, address）
- `distanceMeters`: 行程距离（米）
- `startOdometer` / `endOdometer`: 起止里程表读数（米）
- `fuelConsumedMl`: 燃油消耗（毫升）
- `tollMeters`: 收费路段长度（米）

## 查询参数

### 新版 API 参数:
- `ids` (必需): 资产ID列表，最多50个
- `startTime` (必需): RFC 3339 时间戳
- `endTime`: 结束时间（不提供则持续返回新数据）
- `queryBy`: 查询依据（updatedAtTime 或 tripStartTime）
- `completionStatus`: 过滤状态（inProgress/completed/all）
- `includeAsset`: 是否返回完整资产信息
- `after`: 分页游标

### 遗留 API 参数:
- `vehicleId` (必需): 车辆ID
- `startMs` (必需): 开始时间（UNIX毫秒）
- `endMs` (必需): 结束时间（限制90天窗口）

## 重要特性

1. **分页支持**: 使用 cursor-based 分页
2. **实时流**: 新版 API 支持实时数据流（不提供 endTime）
3. **地理信息**: 自动反向地理编码，提供地址和地理围栏信息
4. **多维度查询**: 可按更新时间或行程开始时间查询
5. **燃油和里程**: 遗留 API 提供详细的燃油消耗和里程表数据

## 认证方式
- Bearer Token 认证
- OAuth2 支持（用于市场应用）

## 使用场景

这些 API 主要用于**车队管理系统**，实现以下业务功能：
- 车辆行程追踪
- 路线优化
- 成本分析
- 司机行为监控
- 燃油消耗统计
- 里程管理
- 地理围栏监控
