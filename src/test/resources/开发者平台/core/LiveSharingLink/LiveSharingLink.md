# LiveSharingLink 完整文档

## 概述

LiveSharingLink（实时分享链接）是 Samsara API 中的一个核心功能，用于创建和管理车辆/资产位置的实时共享链接。这是 Samsara 车队管理系统的一部分，允许用户生成可分享的 URL，让外部人员（如客户）实时查看车辆或资产的位置信息。

## 业务用途

LiveSharingLink 主要用于以下业务场景：

1. **客户透明度**：向客户提供实时配送跟踪链接，让客户随时了解货物位置
2. **物流协调**：与合作伙伴共享车辆位置，便于协调接货和配送
3. **服务可见性**：为服务行业（如维修、安装）提供技术人员到达时间的实时更新
4. **路线共享**：分享整个路线的进度，包括多个停靠点
5. **临时访问**：为不需要完整系统访问权限的外部人员提供有限的位置信息

## API 端点

**Base URL**:
- 美国: `https://api.samsara.com`
- 欧盟: `https://api.eu.samsara.com`
- 加拿大: `https://api.ca.samsara.com`

**资源路径**: `/live-shares`

## 认证

使用 Bearer Token 认证：
```
Authorization: Bearer {access_token}
```

**所需权限**：
- 创建/更新/删除：需要 **Write Live Sharing Links** 权限
- 查询：需要 **Read Live Sharing Links** 权限

## LiveSharingLink 对象结构

### 核心属性

| 字段 | 类型 | 必填 | 描述 |
|------|------|------|------|
| id | string | 是 | Live Sharing Link 的唯一标识符 |
| name | string | 是 | Live Sharing Link 的名称（最大255字符） |
| type | enum | 是 | 链接类型：`assetsLocation`、`assetsNearLocation`、`assetsOnRoute` |
| liveSharingUrl | string | 是 | 可分享的 URL，用于查看车辆/资产位置 |
| description | string | 否 | 描述信息（最大255字符，不适用于 assetsOnRoute 类型） |
| expiresAtTime | string | 否 | 链接过期时间（RFC 3339 格式），不设置则永不过期 |

## 三种链接类型详解

### 1. assetsLocation（按资产）

**用途**：跟踪特定资产的位置，并显示目的地和预计到达时间（ETA）

**配置对象**：`assetsLocationLinkConfig`

**属性**：
- `assetId` (string): 要显示的资产唯一 ID
- `tagIds` (array): 标签 ID 数组，用于按标签过滤资产
- `location` (object): 目的地位置信息
  - `name` (string, 必填): 位置名称
  - `formattedAddress` (string, 必填): 格式化地址
  - `latitude` (number, 必填): 纬度
  - `longitude` (number, 必填): 经度

**响应额外字段**：
- `tags` (array): 关联的标签列表（仅在按标签配置时返回）

**使用场景**：
- 向客户提供特定配送车辆的实时位置
- 显示车辆到达指定地址的预计时间

### 2. assetsNearLocation（按位置）

**用途**：显示指定地址附近的所有资产

**配置对象**：`assetsNearLocationLinkConfig`

**属性**：
- `addressId` (string, 必填): 地址 ID（可以是 Samsara ID 或外部 ID）

**使用场景**：
- 显示某个仓库或配送中心附近的所有车辆
- 查看特定区域内的可用资产

### 3. assetsOnRoute（按循环路线）

**用途**：跟踪循环路线上的资产

**配置对象**：`assetsOnRouteLinkConfig`

**属性**：
- `recurringRouteId` (string, 必填): 循环路线的 Samsara ID

**特殊说明**：
- 此类型不支持 `description` 字段

**使用场景**：
- 跟踪固定配送路线的进度
- 监控定期服务路线

## API 操作

### 1. 创建 Live Sharing Link

**端点**: `POST /live-shares`

**速率限制**: 100 请求/分钟

**请求体示例**：
```json
{
  "name": "Example Live Sharing Link name",
  "type": "assetsLocation",
  "description": "Sample description",
  "expiresAtTime": "2020-01-27T07:06:25Z",
  "assetsLocationLinkConfig": {
    "assetId": "1234",
    "location": {
      "name": "Suburbs",
      "formattedAddress": "1990 Alameda Street, San Francisco, CA 94103",
      "latitude": 37.456345,
      "longitude": 34.5633749
    },
    "tagIds": ["48923049", "198349"]
  }
}
```

**响应示例**：
```json
{
  "data": {
    "id": "leesdwqjx42dkvp86so",
    "name": "Example Live Sharing Link name",
    "type": "assetsLocation",
    "liveSharingUrl": "https://cloud.samsara.com/o/123456/fleet/viewer/address/7hf4lnu455wep22rtun",
    "description": "Sample description",
    "expiresAtTime": "2020-01-27T07:06:25Z",
    "assetsLocationLinkConfig": {
      "assetId": "1234",
      "location": {
        "name": "Suburbs",
        "formattedAddress": "1990 Alameda Street, San Francisco, CA 94103",
        "latitude": 37.456345,
        "longitude": 34.5633749
      }
    }
  }
}
```

### 2. 获取 Live Sharing Links

**端点**: `GET /live-shares`

**速率限制**: 5 请求/秒

**查询参数**：
- `ids` (array): 按 Live Share Link ID 列表过滤
- `type` (enum): 按类型过滤，默认 `all`
  - 可选值: `all`, `assetsLocation`, `assetsNearLocation`, `assetsOnRoute`
- `limit` (integer): 返回对象数量限制，默认和最大值为 100
- `after` (string): 分页游标，用于获取下一页结果

**响应示例**：
```json
{
  "data": [
    {
      "id": "leesdwqjx42dkvp86so",
      "name": "Example Live Sharing Link name",
      "type": "assetsLocation",
      "liveSharingUrl": "https://cloud.samsara.com/o/123456/fleet/viewer/address/7hf4lnu455wep22rtun",
      "description": "Sample description",
      "expiresAtTime": "2020-01-27T07:06:25Z"
    }
  ],
  "pagination": {
    "endCursor": "MjkY",
    "hasNextPage": true
  }
}
```

**注意**：此端点只返回未过期的 Live Sharing Links

### 3. 更新 Live Sharing Link

**端点**: `PATCH /live-shares?id={id}`

**速率限制**: 100 请求/分钟

**查询参数**：
- `id` (string, 必填): Live Sharing Link 的唯一标识符

**请求体示例**：
```json
{
  "name": "Updated Live Sharing Link name",
  "description": "Updated description",
  "expiresAtTime": "2020-02-27T07:06:25Z"
}
```

**可更新字段**：
- `name` (必填)
- `description` (可选)
- `expiresAtTime` (可选)

**注意**：
- 只能更新未过期的链接
- 不能修改链接的类型和配置对象
- 过期时间不能设置为过去的时间

### 4. 删除 Live Sharing Link

**端点**: `DELETE /live-shares?id={id}`

**速率限制**: 100 请求/分钟

**查询参数**：
- `id` (string, 必填): Live Sharing Link 的唯一标识符

**响应**: 204 No Content

**注意**：只能删除未过期的链接

## 错误响应

所有端点都支持以下标准错误响应：

| 状态码 | 描述 |
|--------|------|
| 400 | Bad Request - 请求参数无效 |
| 401 | Unauthorized - 认证失败或 token 无效 |
| 404 | Not Found - 资源不存在 |
| 405 | Method Not Allowed - HTTP 方法不允许 |
| 429 | Too Many Requests - 超过速率限制 |
| 500 | Internal Server Error - 服务器内部错误 |
| 501 | Not Implemented - 端点未实现 |
| 502 | Bad Gateway - 网关错误 |
| 503 | Service Unavailable - 服务不可用 |
| 504 | Gateway Timeout - 网关超时 |

**错误响应格式**：
```json
{
  "message": "Error description",
  "requestId": "8916e1c1"
}
```

## 重要特性和限制

### 速率限制
- **创建/更新/删除**: 100 请求/分钟
- **查询**: 5 请求/秒

### 数据限制
- **name**: 最大 255 字符
- **description**: 最大 255 字符
- **查询限制**: 单次最多返回 100 条记录

### 生命周期管理
- 链接可以设置过期时间（`expiresAtTime`）
- 不设置过期时间则永不过期
- 过期时间必须是未来时间
- 只能查询、更新和删除未过期的链接
- 过期的链接会自动失效

### 分页
- 使用游标分页（cursor-based pagination）
- 通过 `after` 参数和 `endCursor` 实现翻页
- `hasNextPage` 指示是否有更多数据

## 标签（Tags）功能

在 `assetsLocation` 类型中，可以使用标签来过滤资产：

**请求时**：
- 使用 `tagIds` 数组指定标签 ID

**响应时**：
- 返回 `tags` 数组，包含标签详细信息
- 每个标签对象包含：
  - `id`: 标签 ID
  - `name`: 标签名称
  - `parentTagId`: 父标签 ID（如果是分层标签）

**使用场景**：
- 按车队分组共享位置
- 按区域过滤资产
- 按车辆类型分类

## 最佳实践

1. **安全性**
   - 妥善保管 API token
   - 为外部共享设置合理的过期时间
   - 定期审查和清理不再使用的链接

2. **性能优化**
   - 使用分页获取大量链接
   - 利用类型过滤减少不必要的数据传输
   - 注意速率限制，避免频繁调用

3. **用户体验**
   - 为链接设置有意义的名称和描述
   - 在适当的时候设置过期时间
   - 为客户提供清晰的位置信息和 ETA

4. **错误处理**
   - 检查 `requestId` 以便排查问题
   - 实现重试机制处理临时错误
   - 妥善处理 404 错误（链接可能已过期或删除）

## 集成示例场景

### 场景 1：配送跟踪
```
1. 订单确认后，创建 assetsLocation 类型的链接
2. 指定配送车辆的 assetId 和客户地址
3. 将 liveSharingUrl 发送给客户（通过短信或邮件）
4. 客户可以实时查看配送进度和预计到达时间
5. 配送完成后，链接自动过期
```

### 场景 2：区域车队监控
```
1. 创建 assetsNearLocation 类型的链接
2. 指定仓库或配送中心的 addressId
3. 分享给区域经理或合作伙伴
4. 实时查看该区域所有可用车辆
5. 便于调度和资源分配
```

### 场景 3：固定路线共享
```
1. 创建 assetsOnRoute 类型的链接
2. 指定循环路线的 recurringRouteId
3. 分享给沿途的客户或合作伙伴
4. 客户可以查看整个路线的进度
5. 适用于定期配送或服务路线
```

## 技术规范

- **API 版本**: 2025-10-23
- **OpenAPI 规范**: 3.0.1
- **认证方式**: Bearer Token / OAuth2
- **数据格式**: JSON
- **时间格式**: RFC 3339
- **字符编码**: UTF-8

## 相关资源

- Samsara 开发者文档: https://developers.samsara.com
- API 速率限制说明: https://developers.samsara.com/docs/rate-limits
- 认证和权限: https://developers.samsara.com/docs/authentication
- 标签使用指南: https://kb.samsara.com/hc/en-us/articles/360026674631-Using-Tags-and-Tag-Nesting
- 反馈提交: https://forms.gle/zkD4NCH7HjKb7mm69
- 技术支持: https://www.samsara.com/help

## 总结

LiveSharingLink 是 Samsara 车队管理系统中的关键功能，它通过生成可分享的 URL，让企业能够安全、便捷地与客户和合作伙伴共享实时位置信息。该功能支持三种不同的共享模式（按资产、按位置、按路线），可以满足各种业务场景的需求。通过合理使用 LiveSharingLink，企业可以提高客户满意度、优化物流协调、增强服务透明度。
