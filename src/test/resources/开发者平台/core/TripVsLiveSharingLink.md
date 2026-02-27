# Trip vs LiveSharingLink 核心差异对比

## 概述

Trip 和 LiveSharingLink 是 Samsara 车队管理系统中两个不同但互补的功能模块。本文档详细对比这两个功能的差异、使用场景和最佳实践。

---

## 1. 业务目的对比

| 维度 | Trip（行程） | LiveSharingLink（实时分享链接） |
|------|-------------|-------------------------------|
| **主要用途** | 记录和查询历史行程数据 | 创建实时位置共享链接 |
| **数据性质** | 历史数据 + 进行中的行程 | 实时位置信息 |
| **目标用户** | 内部管理人员、调度员 | 外部客户、合作伙伴 |
| **核心价值** | 分析、统计、成本核算 | 透明度、客户体验 |
| **访问方式** | API 调用（需认证） | 公开 URL（无需认证） |

---

## 2. 功能特性对比

### Trip（行程追踪）功能清单

- ✓ 查询历史行程记录
- ✓ 获取行程详细数据（距离、时间、燃油等）
- ✓ 支持按时间范围查询
- ✓ 提供起止位置、里程表读数
- ✓ 记录燃油消耗、收费路段
- ✓ 关联司机和副驾驶信息
- ✓ 支持分页查询
- ✓ 实时流式数据（新版 API）

### LiveSharingLink（实时分享）功能清单

- ✓ 创建可分享的实时位置链接
- ✓ 设置链接过期时间
- ✓ 三种分享模式（按资产/按位置/按路线）
- ✓ 显示预计到达时间（ETA）
- ✓ 支持标签过滤
- ✓ 管理链接生命周期（CRUD 操作）
- ✓ 自定义链接名称和描述
- ✓ 无需认证的公开访问

---

## 3. 数据结构对比

### Trip 对象核心字段

```json
{
  "asset": {
    "id": "12345",
    "name": "MyAsset-1234",
    "type": "vehicle",
    "vin": "1GBJ6P1B2HV112765"
  },
  "completionStatus": "completed",
  "tripStartTime": "2024-04-16T19:08:25Z",
  "tripEndTime": "2024-04-16T20:00:00Z",
  "createdAtTime": "2024-04-16T19:08:25Z",
  "updatedAtTime": "2024-04-16T20:00:00Z",
  "startLocation": {
    "latitude": 37.7749,
    "longitude": -122.4194,
    "address": {
      "street": "Main Street",
      "city": "San Francisco",
      "state": "CA"
    }
  },
  "endLocation": {
    "latitude": 37.7849,
    "longitude": -122.4094,
    "address": {
      "street": "Market Street",
      "city": "San Francisco",
      "state": "CA"
    }
  },
  "distanceMeters": 2500,
  "fuelConsumedMl": 75700,
  "startOdometer": 210430450,
  "endOdometer": 210430500,
  "tollMeters": 32000
}
```

### LiveSharingLink 对象核心字段

```json
{
  "id": "leesdwqjx42dkvp86so",
  "name": "客户订单 #12345 配送跟踪",
  "type": "assetsLocation",
  "liveSharingUrl": "https://cloud.samsara.com/o/123456/fleet/viewer/address/7hf4lnu455wep22rtun",
  "description": "预计今日下午送达",
  "expiresAtTime": "2024-04-17T23:59:59Z",
  "assetsLocationLinkConfig": {
    "assetId": "1234",
    "location": {
      "name": "客户配送地址",
      "formattedAddress": "1990 Alameda Street, San Francisco, CA 94103",
      "latitude": 37.456345,
      "longitude": -122.5633749
    },
    "tagIds": ["48923049", "198349"]
  }
}
```

---

## 4. API 操作对比

| 操作类型 | Trip | LiveSharingLink |
|---------|------|-----------------|
| **查询（GET）** | ✓ GET /trips/stream<br>✓ GET /v1/fleet/trips | ✓ GET /live-shares |
| **创建（POST）** | ✗ 自动生成（系统记录） | ✓ POST /live-shares |
| **更新（PATCH）** | ✗ 不支持 | ✓ PATCH /live-shares |
| **删除（DELETE）** | ✗ 不支持 | ✓ DELETE /live-shares |

### Trip API 端点

**新版 API**:
- `GET /trips/stream` - 获取行程流数据

**遗留 API**:
- `GET /v1/fleet/trips` - 获取车辆行程（90天窗口限制）

### LiveSharingLink API 端点

- `POST /live-shares` - 创建分享链接
- `GET /live-shares` - 获取分享链接列表
- `PATCH /live-shares?id={id}` - 更新分享链接
- `DELETE /live-shares?id={id}` - 删除分享链接

---

## 5. 使用场景对比

### Trip 典型使用场景

#### 场景 1：车队运营分析
```
目标：分析上月车队运营效率
步骤：
1. 查询上月所有车辆的行程记录
2. 统计总里程、平均行程时长
3. 计算燃油消耗和成本
4. 分析司机驾驶行为
5. 生成月度运营报表
6. 识别优化机会
```

#### 场景 2：成本核算
```
目标：计算特定项目的运输成本
步骤：
1. 按资产 ID 查询相关行程
2. 汇总行程距离和燃油消耗
3. 计算收费路段费用
4. 统计司机工时
5. 生成项目成本报告
```

#### 场景 3：合规审计
```
目标：审计司机工作时间和路线
步骤：
1. 查询特定司机的所有行程
2. 验证行程起止时间
3. 检查路线合规性
4. 生成审计报告
```

### LiveSharingLink 典型使用场景

#### 场景 1：客户配送跟踪
```
目标：让客户实时查看配送进度
步骤：
1. 订单确认后创建 assetsLocation 类型链接
2. 指定配送车辆 ID 和客户地址
3. 设置链接 24 小时后过期
4. 通过短信/邮件发送链接给客户
5. 客户点击链接查看实时位置和 ETA
6. 配送完成后链接自动失效
```

#### 场景 2：区域车队监控
```
目标：与合作伙伴共享区域车队位置
步骤：
1. 创建 assetsNearLocation 类型链接
2. 指定仓库或配送中心地址 ID
3. 设置链接 7 天后过期
4. 分享给区域经理或合作伙伴
5. 实时查看该区域所有可用车辆
6. 便于调度和资源分配
```

#### 场景 3：固定路线共享
```
目标：让客户查看定期配送路线进度
步骤：
1. 创建 assetsOnRoute 类型链接
2. 指定循环路线 ID
3. 设置链接长期有效（或不设置过期）
4. 分享给沿途的固定客户
5. 客户可以查看整个路线的实时进度
6. 适用于定期配送或服务路线
```

---

## 6. 关键特性对比

| 特性维度 | Trip | LiveSharingLink |
|---------|------|-----------------|
| **时间维度** | 历史 + 当前进行中 | 实时 |
| **访问控制** | 需要 API Token 认证 | 公开 URL（无需认证） |
| **数据详细度** | 详细（里程、燃油、司机、收费等） | 简化（位置、ETA） |
| **数据持久性** | 永久存储 | 临时（可设置过期） |
| **分页支持** | ✓ Cursor-based | ✓ Cursor-based |
| **实时更新** | 支持流式查询 | 实时位置更新 |
| **地理信息** | 起止位置、地址、地理围栏 | 当前位置、目的地、ETA |

---

## 7. 速率限制对比

### Trip API 速率限制

| 端点 | 限制 |
|------|------|
| GET /trips/stream | 5 请求/秒 |
| GET /v1/fleet/trips | 标准限制 |

### LiveSharingLink API 速率限制

| 操作类型 | 限制 |
|---------|------|
| GET（查询） | 5 请求/秒 |
| POST/PATCH/DELETE（写入） | 100 请求/分钟 |

---

## 8. 权限要求对比

### Trip 所需权限

- **Read Trips** - 查询新版 API 行程数据
- **Read Vehicle Trips** - 查询遗留 API 行程数据（仅限遗留端点）

### LiveSharingLink 所需权限

- **Read Live Sharing Links** - 查询分享链接
- **Write Live Sharing Links** - 创建、更新、删除分享链接

---

## 9. 数据字段详细对比

### 位置信息对比

| 字段类型 | Trip | LiveSharingLink |
|---------|------|-----------------|
| **GPS 坐标** | ✓ 起点和终点 | ✓ 当前位置和目的地 |
| **地址信息** | ✓ 完整地址（街道、城市、州等） | ✓ 格式化地址 |
| **地理围栏** | ✓ 1000米范围内最近的地理围栏 | ✗ 不包含 |
| **方向角度** | ✓ headingDegrees | ✗ 不包含 |
| **GPS 精度** | ✓ accuracyMeters | ✗ 不包含 |
| **ETA** | ✗ 不包含 | ✓ 预计到达时间 |

### 时间信息对比

| 字段类型 | Trip | LiveSharingLink |
|---------|------|-----------------|
| **开始时间** | ✓ tripStartTime | ✗ 不适用 |
| **结束时间** | ✓ tripEndTime | ✗ 不适用 |
| **创建时间** | ✓ createdAtTime | ✗ 不包含 |
| **更新时间** | ✓ updatedAtTime | ✗ 不包含 |
| **过期时间** | ✗ 不适用 | ✓ expiresAtTime |

### 车辆/资产信息对比

| 字段类型 | Trip | LiveSharingLink |
|---------|------|-----------------|
| **资产 ID** | ✓ asset.id | ✓ assetId（配置中） |
| **资产名称** | ✓ asset.name | ✗ 不包含 |
| **资产类型** | ✓ asset.type | ✗ 不包含 |
| **VIN** | ✓ asset.vin | ✗ 不包含 |
| **司机 ID** | ✓ driverId（遗留 API） | ✗ 不包含 |
| **标签** | ✗ 不包含 | ✓ tagIds/tags |

### 行程指标对比

| 指标类型 | Trip | LiveSharingLink |
|---------|------|-----------------|
| **行程距离** | ✓ distanceMeters | ✗ 不适用 |
| **燃油消耗** | ✓ fuelConsumedMl | ✗ 不适用 |
| **里程表读数** | ✓ startOdometer/endOdometer | ✗ 不适用 |
| **收费路段** | ✓ tollMeters | ✗ 不适用 |
| **完成状态** | ✓ completionStatus | ✗ 不适用 |

---

## 10. 核心区别总结

### Trip（内部管理工具）

**定位**：数据分析和运营管理工具

**特点**：
- 面向内部管理人员和调度员
- 提供详细的历史行程数据
- 支持成本分析和效率优化
- 只读性质，数据由系统自动生成
- 永久存储，支持长期分析
- 需要 API 认证访问

**核心问题**：
- 车辆去了哪里？
- 行驶了多远？
- 消耗了多少燃油？
- 司机是谁？
- 成本是多少？

### LiveSharingLink（外部共享工具）

**定位**：客户体验和透明度工具

**特点**：
- 面向外部客户和合作伙伴
- 提供实时位置和 ETA 信息
- 提升客户满意度和服务透明度
- 支持完整的 CRUD 操作
- 临时性质，可设置过期时间
- 公开 URL，无需认证

**核心问题**：
- 车辆现在在哪里？
- 什么时候能到达？
- 如何与客户分享这些信息？
- 如何控制访问权限？

---

## 11. 互补关系

Trip 和 LiveSharingLink 是**互补而非替代**的关系：

```
┌─────────────────────────────────────────────────────────┐
│                    完整的车队管理流程                      │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  1. 订单创建                                             │
│     └─> 使用 LiveSharingLink 创建客户跟踪链接            │
│                                                         │
│  2. 配送进行中                                           │
│     └─> 客户通过 LiveSharingLink 查看实时位置和 ETA      │
│                                                         │
│  3. 配送完成                                             │
│     └─> LiveSharingLink 自动过期                        │
│     └─> Trip 记录完整的行程数据                          │
│                                                         │
│  4. 数据分析                                             │
│     └─> 使用 Trip API 查询历史数据                       │
│     └─> 生成报表、计算成本、优化路线                      │
│                                                         │
└─────────────────────────────────────────────────────────┘
```

---

## 12. 选择指南

### 使用 Trip API 的场景

✓ **需要历史数据分析**
- 生成月度/季度运营报表
- 分析车队效率趋势
- 计算运输成本

✓ **需要详细的行程指标**
- 燃油消耗统计
- 里程表读数验证
- 收费路段费用计算

✓ **需要司机相关信息**
- 司机工作时间统计
- 驾驶行为分析
- 合规审计

✓ **需要长期数据存储**
- 历史记录查询
- 趋势分析
- 数据归档

### 使用 LiveSharingLink API 的场景

✓ **需要与外部人员共享位置**
- 客户配送跟踪
- 合作伙伴协调
- 临时访问授权

✓ **需要提供实时 ETA**
- 配送时间预估
- 服务到达通知
- 客户期望管理

✓ **需要控制访问时效**
- 临时链接（24小时）
- 项目周期链接（数周）
- 长期链接（定期服务）

✓ **需要简化的位置信息**
- 无需详细的行程数据
- 只关注当前位置和目的地
- 面向非技术用户

---

## 13. 集成最佳实践

### 组合使用示例

#### 完整的配送流程集成

```javascript
// 步骤 1: 订单确认后创建 LiveSharingLink
const createLink = async (orderId, assetId, customerAddress) => {
  const response = await fetch('https://api.samsara.com/live-shares', {
    method: 'POST',
    headers: {
      'Authorization': 'Bearer YOUR_TOKEN',
      'Content-Type': 'application/json'
    },
    body: JSON.stringify({
      name: `订单 ${orderId} 配送跟踪`,
      type: 'assetsLocation',
      description: '预计今日送达',
      expiresAtTime: getExpiryTime(24), // 24小时后过期
      assetsLocationLinkConfig: {
        assetId: assetId,
        location: customerAddress
      }
    })
  });

  const { data } = await response.json();

  // 发送链接给客户
  await sendSMSToCustomer(data.liveSharingUrl);

  return data.id;
};

// 步骤 2: 配送完成后查询行程数据
const analyzeDelivery = async (assetId, startTime, endTime) => {
  const response = await fetch(
    `https://api.samsara.com/trips/stream?` +
    `ids=${assetId}&` +
    `startTime=${startTime}&` +
    `endTime=${endTime}&` +
    `completionStatus=completed`,
    {
      headers: {
        'Authorization': 'Bearer YOUR_TOKEN'
      }
    }
  );

  const { data } = await response.json();

  // 分析行程数据
  const trip = data[0];
  return {
    distance: trip.distanceMeters,
    fuelConsumed: trip.fuelConsumedMl,
    duration: calculateDuration(trip.tripStartTime, trip.tripEndTime),
    cost: calculateCost(trip)
  };
};

// 步骤 3: 生成月度报表
const generateMonthlyReport = async (startDate, endDate) => {
  const trips = await fetchAllTrips(startDate, endDate);

  return {
    totalTrips: trips.length,
    totalDistance: trips.reduce((sum, t) => sum + t.distanceMeters, 0),
    totalFuel: trips.reduce((sum, t) => sum + t.fuelConsumedMl, 0),
    totalCost: trips.reduce((sum, t) => sum + calculateCost(t), 0)
  };
};
```

---

## 14. 常见问题

### Q1: 可以通过 LiveSharingLink 获取历史行程数据吗？
**A**: 不可以。LiveSharingLink 只提供实时位置信息，不包含历史行程数据。如需历史数据，请使用 Trip API。

### Q2: Trip API 可以创建或修改行程吗？
**A**: 不可以。Trip 数据由系统自动生成和记录，API 只提供查询功能。

### Q3: LiveSharingLink 的 URL 需要认证吗？
**A**: 不需要。LiveSharingLink 生成的 URL 是公开的，任何人都可以访问（在过期之前）。这是设计用于与外部人员共享的。

### Q4: 如何确保 LiveSharingLink 的安全性？
**A**:
- 设置合理的过期时间
- 使用难以猜测的 URL（系统自动生成）
- 定期审查和清理不再使用的链接
- 只分享给需要的人员

### Q5: Trip 数据会保存多久？
**A**: Trip 数据永久保存在系统中，可以随时查询历史记录。

### Q6: 可以同时使用两个 API 吗？
**A**: 可以，而且推荐这样做。在配送过程中使用 LiveSharingLink 提供实时跟踪，配送完成后使用 Trip API 进行数据分析和成本核算。

---

## 15. 技术规范对比

| 规范项 | Trip | LiveSharingLink |
|-------|------|-----------------|
| **API 版本** | 2025-10-23 | 2025-10-23 |
| **OpenAPI 规范** | 3.0.1 | 3.0.1 |
| **认证方式** | Bearer Token | Bearer Token（API）<br>无认证（分享 URL） |
| **数据格式** | JSON | JSON |
| **时间格式** | RFC 3339 | RFC 3339 |
| **分页方式** | Cursor-based | Cursor-based |
| **字符编码** | UTF-8 | UTF-8 |

---

## 16. 总结

Trip 和 LiveSharingLink 是 Samsara 车队管理系统中两个核心但用途不同的功能：

**Trip** 是面向内部的**数据分析工具**，用于：
- 记录和查询历史行程数据
- 支持运营分析和成本核算
- 提供详细的车辆、司机和行程指标
- 帮助优化车队效率

**LiveSharingLink** 是面向外部的**客户体验工具**，用于：
- 创建实时位置共享链接
- 提升客户满意度和服务透明度
- 简化外部人员的访问流程
- 提供临时、可控的位置信息访问

两者结合使用可以构建完整的车队管理和客户服务解决方案，既满足内部运营需求，又提升外部客户体验。
