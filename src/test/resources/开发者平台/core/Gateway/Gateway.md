# Gateway 对象详细说明

## 概述

Gateway（网关）是 Samsara 提供的物理硬件设备，用于车队管理和资产追踪。它是 Samsara IoT 平台的核心组件，安装在车辆、设备或拖车等资产上，负责收集传感器数据并通过蜂窝网络传输到云端。

## 业务用途

Gateway 主要用于以下业务场景：

1. **车队管理与追踪**
   - 实时追踪车辆位置和状态
   - 监控车辆运行数据
   - 管理整个车队的资产

2. **传感器数据采集**
   - 从车辆和设备收集各类传感器数据
   - 支持连接多种配件设备进行扩展监控
   - 实时数据传输和分析

3. **资产连接状态监控**
   - 监控设备的健康状态
   - 追踪最后连接时间
   - 检测设备离线、电池低电量等异常情况

4. **数据通信管理**
   - 通过蜂窝网络传输数据
   - 支持 WiFi 热点功能
   - 监控数据使用量

5. **配件设备支持**
   - 连接和管理配件设备（如 EM11 等）
   - 扩展监控能力

## Gateway 对象结构

### 核心属性

#### serial（必需）
- **类型**: String
- **描述**: Gateway 的序列号，是设备的唯一标识符
- **格式**: `XXXX-XXX-XXX` 或 `DC_XXXXXXXXXX` 或 `SC_XXXXXXXXXX`
- **示例**: `"GFRV-43N-VGX"`
- **说明**: 序列号可以在设备标签、包装或订单确认邮件中找到

#### model（必需）
- **类型**: String (枚举)
- **描述**: Gateway 的型号
- **可选值**:
  - AG 系列: `AG15`, `AG24`, `AG24EU`, `AG26`, `AG26EU`, `AG41`, `AG41EU`, `AG45`, `AG45EU`, `AG46`, `AG46EU`, `AG46P`, `AG46PEU`, `AG51`, `AG51EU`, `AG52`, `AG52EU`, `AG53`, `AG53EU`
  - IG 系列: `IG15`, `IG21`, `IG41`, `IG61`
  - SG 系列: `SG1`, `SG1B`, `SG1G`, `SG1G32`, `SG1x`
  - VG 系列: `VG32`, `VG33`, `VG34`, `VG34EU`, `VG34FN`, `VG34M`, `VG54ATT`, `VG54EU`, `VG54FN`, `VG54NA`, `VG54NAE`, `VG54NAH`, `VG55EU`, `VG55FN`, `VG55NA`
- **示例**: `"VG34"`

### 关联属性

#### asset（可选）
- **类型**: Object
- **描述**: Gateway 安装所在资产的信息
- **属性**:
  - `id` (String): 资产的唯一 Samsara ID，创建资产时自动生成且不可更改
    - 示例: `"8393848111"`
    - 用途: 可用于 PATCH vehicle、equipment 或 trailer 端点来更新资产
  - `externalIds` (Object): 外部 ID 映射表
    - 类型: Map<String, String>
    - 用于关联外部系统的标识符

#### connectionStatus（可选）
- **类型**: Object
- **描述**: Gateway 的连接状态信息
- **属性**:
  - `healthStatus` (String): 最新的健康状态
    - 可选值:
      - `Status Not Set`: 状态未设置
      - `Connected`: 已连接
      - `Not Installed`: 未安装
      - `Power Source Off - Active Vehicle`: 电源关闭 - 活跃车辆
      - `Power Source Off - Inactive Vehicle`: 电源关闭 - 非活跃车辆
      - `Weak Cellular Signal`: 蜂窝信号弱
      - `Requires Investigation`: 需要调查
      - `Requires Charge`: 需要充电
      - `Unsupported Product`: 不支持的产品
      - `Low Battery. Replace Device.`: 电池低，需要更换设备
      - `Low Vehicle Battery`: 车辆电池低
      - `Unplugged`: 未插电
      - `Low Charging State`: 充电状态低
      - `Vehicle Off`: 车辆关闭
      - `Weak GPS Signal`: GPS 信号弱
      - `Low Gateway Battery`: Gateway 电池低
      - `Low Gateway Battery (AG24/AG45/AG26/AG46/AG46-P)`: 特定型号电池低
      - `Temporarily Offline`: 暂时离线
      - `Prolonged Offline`: 长时间离线
      - `Recently Offline`: 最近离线
      - `Replacement Required`: 需要更换
      - `Status Unknown`: 状态未知
    - 示例: `"Not Installed"`
  - `lastConnected` (String): Gateway 最后连接的时间
    - 格式: RFC 3339 格式，支持毫秒精度和时区
    - 示例: `"2019-06-13T19:08:25Z"`, `"2019-06-13T19:08:25.455Z"`, `"2015-09-15T14:00:12-04:00"`

#### dataUsageLast30Days（可选）
- **类型**: Object
- **描述**: Gateway 最近 30 天的数据使用量信息（单位：字节）
- **属性**:
  - `cellularDataUsageBytes` (Integer/Long): 蜂窝数据使用量（字节）
    - 格式: int64
    - 示例: `9113941723943371000`
  - `hotspotUsageBytes` (Integer/Long): WiFi 热点数据使用量（字节）
    - 格式: int64
    - 示例: `1229880709321352700`

#### accessoryDevices（可选）
- **类型**: Array
- **描述**: 连接到 Gateway 的配件设备列表
- **数组元素属性**:
  - `model` (String): 配件设备的产品型号名称
    - 示例: `"EM11"`
  - `serial` (String): 配件设备的序列号
    - 示例: `"ABCD-123-EFG"`

## API 操作

### 1. 激活 Gateway (POST /gateways)

**功能**: 激活一个新的 Gateway 并将其关联到组织

**请求参数**:
```json
{
  "serial": "GFRV-43N-VGX"
}
```

**响应示例**:
```json
{
  "data": {
    "serial": "GFRV-43N-VGX",
    "model": "VG34",
    "asset": {
      "id": "8393848111",
      "externalIds": {}
    },
    "connectionStatus": {
      "healthStatus": "Not Installed",
      "lastConnected": "2019-06-13T19:08:25Z"
    },
    "dataUsageLast30Days": {
      "cellularDataUsageBytes": 9113941723943371000,
      "hotspotUsageBytes": 1229880709321352700
    },
    "accessoryDevices": [
      {
        "model": "EM11",
        "serial": "ABCD-123-EFG"
      }
    ]
  }
}
```

**端点**: `POST https://api.samsara.com/gateways`

**权限要求**: 需要 API token 具有 "Write Gateways" 权限（Setup & Administration 类别）

**速率限制**: 100 请求/分钟

**重要说明**:
- 每个设备的序列号可以在设备标签、包装或订单确认邮件中找到
- 如果返回 404 Not Found 错误，可能意味着序列号未找到或设备已被激活

### 2. 列出所有 Gateway (GET /gateways)

**功能**: 获取组织中所有已激活的 Gateway 列表

**查询参数**:
- `models` (可选): 按型号过滤，逗号分隔的型号列表
- `after` (可选): 分页游标，用于获取下一页结果

**响应示例**:
```json
{
  "data": [
    {
      "serial": "GFRV-43N-VGX",
      "model": "VG34",
      "asset": {
        "id": "8393848111"
      },
      "connectionStatus": {
        "healthStatus": "Connected",
        "lastConnected": "2019-06-13T19:08:25Z"
      }
    }
  ],
  "pagination": {
    "endCursor": "MjkY",
    "hasNextPage": true
  }
}
```

**端点**: `GET https://api.samsara.com/gateways`

**权限要求**: 需要 API token 具有 "Read Gateways" 权限（Setup & Administration 类别）

**速率限制**: 5 请求/秒

**分页说明**:
- 使用 `pagination.endCursor` 作为下一次请求的 `after` 参数
- `hasNextPage` 为 true 表示还有更多数据

### 3. 停用 Gateway (DELETE /gateways/{id})

**功能**: 停用一个 Gateway，将其从组织中移除

**路径参数**:
- `id`: Gateway 序列号（格式：`XXXX-XXX-XXX`）

**响应**:
- 成功时返回 204 No Content（无响应体）

**端点**: `DELETE https://api.samsara.com/gateways/{id}`

**权限要求**: 需要 API token 具有 "Write Gateways" 权限（Setup & Administration 类别）

**速率限制**: 100 请求/分钟

**示例**:
```bash
DELETE https://api.samsara.com/gateways/GFRV-43N-VGX
```

## 认证与授权

### 认证方式
所有 Gateway API 都使用 Bearer Token 认证：

```
Authorization: Bearer {access_token}
```

### API Token 管理
- 在 Samsara Dashboard 中管理 API tokens
- 路径: `Settings -> Organization -> API Tokens`
- 必须通过 HTTPS 发送请求

### OAuth2 支持
如果为 Samsara marketplace 构建应用，也可以使用 OAuth2：
- Authorization URL: `https://api.samsara.com/oauth2/authorize`
- Token URL: `https://api.samsara.com/oauth2/token`
- Flow: accessCode

### 权限范围
- **Read Gateways**: 允许读取 Gateway 信息（GET 操作）
- **Write Gateways**: 允许创建和删除 Gateway（POST、DELETE 操作）

## API 端点

### 区域端点
根据组织所在区域使用不同的 API 端点：

- **北美**: `https://api.samsara.com`
- **欧洲**: `https://api.eu.samsara.com`
- **加拿大**: `https://api.ca.samsara.com`

### 旧版端点
旧版 API 使用以下格式：
- `https://api.samsara.com/v1/<endpoint>`
- `https://api.eu.samsara.com/v1/<endpoint>`

## 错误处理

### 常见错误响应

所有错误响应都包含以下字段：
- `message`: 错误描述信息
- `requestId`: 请求 ID，用于联系支持团队时提供

#### 401 Unauthorized
```json
{
  "message": "Invalid token.",
  "requestId": "8916e1c1"
}
```
**原因**: API token 无效或已过期

#### 404 Not Found
```json
{
  "message": "Object not found.",
  "requestId": "8916e1c1"
}
```
**原因**:
- Gateway 序列号不存在
- Gateway 已被激活（POST 操作时）
- Gateway 未找到（DELETE 操作时）

#### 429 Too Many Requests
```json
{
  "message": "Exceeded rate limit.",
  "requestId": "8916e1c1"
}
```
**原因**: 超过速率限制
- POST/DELETE: 100 请求/分钟
- GET: 5 请求/秒

#### 500 Internal Server Error
```json
{
  "message": "Failed to execute GraphQL query.",
  "requestId": "8916e1c1"
}
```
**原因**: 服务器内部错误

#### 503 Service Unavailable
```json
{
  "message": "context deadline exceeded",
  "requestId": "8916e1c1"
}
```
**原因**: 服务暂时不可用

## 使用场景示例

### 场景 1: 激活新购买的 Gateway 设备
1. 从设备包装上获取序列号（如 `GFRV-43N-VGX`）
2. 调用 POST /gateways API 激活设备
3. 系统返回设备信息，包括型号、连接状态等
4. 将设备安装到车辆或设备上

### 场景 2: 监控车队中所有 Gateway 的健康状态
1. 调用 GET /gateways API 获取所有 Gateway 列表
2. 检查每个 Gateway 的 `connectionStatus.healthStatus`
3. 识别需要维护的设备（如电池低、离线等）
4. 根据 `lastConnected` 时间判断设备是否长时间未连接

### 场景 3: 按型号筛选特定 Gateway
1. 调用 GET /gateways?models=VG34,VG54NA
2. 只返回指定型号的 Gateway
3. 用于特定型号的批量管理或统计

### 场景 4: 停用报废或更换的 Gateway
1. 确定要停用的 Gateway 序列号
2. 调用 DELETE /gateways/{serial} API
3. 设备从组织中移除，不再计费

### 场景 5: 监控数据使用量
1. 调用 GET /gateways API 获取 Gateway 列表
2. 检查 `dataUsageLast30Days` 字段
3. 分析蜂窝数据和热点数据使用情况
4. 优化数据使用策略或调整套餐

## 重要注意事项

### 安全性
1. **保护 API Token**:
   - 不要在公开的代码仓库（如 GitHub）中暴露 API token
   - 不要在客户端代码中包含 API token
   - 定期轮换 API token

2. **使用 HTTPS**:
   - 所有 API 请求必须通过 HTTPS
   - HTTP 请求会被拒绝

### 最佳实践
1. **速率限制管理**:
   - 实现指数退避重试机制
   - 监控 429 错误并调整请求频率
   - 对于批量操作，考虑分批处理

2. **错误处理**:
   - 始终检查 HTTP 状态码
   - 记录 `requestId` 用于问题排查
   - 实现适当的错误重试逻辑

3. **分页处理**:
   - 使用 `pagination.endCursor` 获取所有数据
   - 不要假设单次请求能返回所有结果

4. **数据同步**:
   - 定期轮询 GET /gateways 以保持本地数据最新
   - 监控 `connectionStatus` 变化以及时发现问题

### 限制
1. **序列号格式**: 必须符合指定的正则表达式模式
2. **重复激活**: 已激活的设备无法再次激活
3. **权限要求**: 不同操作需要不同的权限范围
4. **速率限制**: 超过限制会导致请求被拒绝

## 相关资源

### 官方文档
- [Samsara API 概览](https://developers.samsara.com)
- [速率限制说明](https://developers.samsara.com/docs/rate-limits)
- [认证与权限](https://developers.samsara.com/docs/authentication)
- [通用结构说明](https://developers.samsara.com/docs/common-structures)

### 支持
- [API 反馈表单](https://forms.gle/zkD4NCH7HjKb7mm69)
- [技术支持](https://www.samsara.com/help)

## 版本信息
- **API 版本**: 2025-10-23
- **OpenAPI 规范**: 3.0.1
- **文档类型**: Samsara 新一代 API

---

**注**: 本文档基于 Samsara API 官方文档整理，涵盖了 Gateway 对象的所有核心功能和使用细节。
