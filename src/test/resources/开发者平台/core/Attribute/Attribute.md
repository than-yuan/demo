# Attribute 对象完整说明文档

## 一、业务概述

### 1.1 什么是 Attribute（属性）

Attribute（属性）是 Samsara 平台中用于为**驾驶员（Driver）**和**资产（Asset）**添加自定义元数据的核心功能。它允许组织根据自身业务需求，为车队管理中的驾驶员和车辆/设备定义和管理额外的信息字段。

Attribute 本质上是一个"元数据管理系统"，让标准化的 SaaS 平台能够适应千变 万化的企业个性化需求。

### 1.2 业务场景

Attribute 主要用于以下业务场景：

- **驾驶员资质管理**：记录驾驶员的证书类型（如 CDL 商业驾照）、培训记录、技能等级等
- **资产分类管理**：为车辆或设备添加自定义分类标签，如车辆类型、所属部门、维护等级等
- **合规性追踪**：记录合规相关的日期、数值、文本信息
- **自定义业务字段**：根据企业特定需求添加任意自定义字段

### 1.3 核心价值

- 灵活的数据模型，支持多种数据类型
- 可以将属性应用到多个实体（驾驶员或资产）
- 支持预定义值和自由输入
- 便于数据分析和报表生成

---

## 二、Attribute 对象数据结构

### 2.1 核心字段

| 字段名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| `id` | string (UUID) | 是 | Samsara 提供的属性唯一标识符<br>示例：`123e4567-e89b-12d3-a456-426614174000` |
| `name` | string | 是 | 属性名称<br>示例：`License Certifications`（证书类型） |
| `entityType` | enum | 是 | 实体类型，只能是以下两种：<br>- `driver`：驾驶员<br>- `asset`：资产（车辆/设备） |
| `attributeType` | enum | 是 | 属性的数据类型，支持以下类型：<br>- `single-select`：单选<br>- `multi-select`：多选<br>- `text`：文本<br>- `freeform-multi-select`：自由多选<br>- `number`：数字<br>- `date`：日期 |

### 2.2 值相关字段

| 字段名 | 类型 | 说明 |
|--------|------|------|
| `stringValues` | array[string] | 字符串类型的可选值列表<br>**注意**：对于 `text` 和 `freeform-multi-select` 类型，此字段为 `null` |
| `numberValues` | array[number] | 数字类型的可选值列表<br>**注意**：对于 `text` 和 `freeform-multi-select` 类型，此字段为 `null` |
| `dateValues` | array[string] | 日期值列表，格式为 RFC 3339（YYYY-MM-DD） |
| `values` | array[object] | 包含 ID 的值对象数组，每个对象包含：<br>- `id`：值的唯一标识符<br>- `stringValue`：人类可读的字符串值<br>**注意**：对于 `text` 和 `freeform-multi-select` 类型，此字段为 `null` |

### 2.3 数字属性专用字段

| 字段名 | 类型 | 说明 |
|--------|------|------|
| `unit` | enum | 数字属性的单位（仅用于 Number 类型），默认值：`NO_UNIT`<br>支持的单位包括：<br>**长度**：METER, INCH, FOOT<br>**重量**：POUND, TON, KILOGRAM<br>**容量**：GALLON, LITER, BARREL<br>**压力**：POUND_PER_SQUARE_INCH, BAR, KILOPASCAL<br>**温度**：FAHRENHEIT, CELSIUS<br>**货币**：USD, CAD, EUR, GBP, MXN<br>**时间**：HOUR, MINUTE, DAY<br>**速度**：MILE_PER_HOUR, KILOMETER_PER_HOUR<br>**功率**：HORSEPOWER, KILOWATT, BTU_PER_HOUR<br>**能量**：KILOWATT_HOUR, BTU<br>**频率**：HERTZ, REVOLUTION_PER_MINUTE<br>**声音**：DECIBEL |

### 2.4 实体关联字段（AttributeEntity）

当获取属性详情时，会返回该属性应用到的所有实体：

| 字段名 | 类型 | 说明 |
|--------|------|------|
| `entities` | array[object] | 应用了此属性的实体列表 |
| `entities[].entityId` | integer | 实体 ID |
| `entities[].name` | string | 实体名称 |
| `entities[].externalIds` | object | 外部 ID 映射<br>示例：`{"maintenanceId": "250020", "payrollId": "ABFS18600"}` |
| `entities[].stringValues` | array[string] | 该实体关联的字符串值 |
| `entities[].numberValues` | array[number] | 该实体关联的数字值 |
| `entities[].dateValues` | array[string] | 该实体关联的日期值 |
| `entities[].values` | array[object] | 该实体关联的值对象（包含 ID） |

---

## 三、API 接口详解

### 3.1 创建属性（Create Attribute）

**接口信息**
- **端点**：`POST /attributes`
- **操作 ID**：`createAttribute`
- **权限要求**：需要 **Write Attributes** 权限

**功能说明**

在组织中创建一个新的属性定义。创建时可以同时指定该属性应用到哪些实体（驾驶员或资产）。

**请求参数**

必填字段：
- `name`：属性名称
- `entityType`：实体类型（driver 或 asset）
- `attributeType`：属性数据类型

可选字段：
- `stringValues`：字符串类型的可选值列表
- `numberValues`：数字类型的可选值列表
- `unit`：数字属性的单位（仅用于 number 类型）
- `entities`：要应用此属性的实体列表

**响应**

成功时返回 200 状态码，包含新创建的属性对象（含 ID）及其应用的实体信息。

**使用场景**
- 为车队管理系统添加新的自定义字段
- 创建驾驶员资质追踪属性
- 定义资产分类标签

---

### 3.2 获取单个属性（Get Attribute）

**接口信息**
- **端点**：`GET /attributes/{id}`
- **操作 ID**：`getAttribute`
- **权限要求**：需要 **Read Attributes** 权限

**功能说明**

根据属性 ID 获取属性的完整信息，包括该属性应用到的所有实体及其值。

**请求参数**

路径参数：
- `id`（必填）：Samsara 提供的属性 UUID

查询参数：
- `entityType`（必填）：实体类型（driver 或 asset）

**响应**

返回 `AttributeExpanded` 对象，包含：
- 属性的基本信息（id, name, attributeType, entityType 等）
- 属性的可选值列表
- `entities` 数组：该属性应用到的所有实体及其具体值

**使用场景**
- 查看某个属性的详细配置
- 获取所有使用该属性的驾驶员或资产列表
- 审计属性的使用情况

---

### 3.3 列出所有属性（List Attributes by Entity Type）

**接口信息**
- **端点**：`GET /attributes`
- **操作 ID**：`getAttributesByEntityType`
- **权限要求**：需要 **Read Attributes** 权限

**功能说明**

获取组织中与驾驶员或资产关联的所有属性列表。支持分页查询。

**请求参数**

查询参数：
- `entityType`（必填）：实体类型（driver 或 asset）
- `limit`（可选）：每页返回的对象数量，默认和最大值为 512
- `after`（可选）：分页游标，用于获取下一页数据

**响应**

返回包含以下内容的对象：
- `data`：属性对象数组
- `pagination`：分页信息
  - `endCursor`：当前页的结束游标
  - `hasNextPage`：是否还有下一页

**使用场景**
- 获取所有驾驶员属性列表
- 获取所有资产属性列表
- 构建属性管理界面

---

### 3.4 更新属性（Update Attribute）

**接口信息**
- **端点**：`PATCH /attributes/{id}`
- **操作 ID**：`updateAttribute`
- **权限要求**：需要 **Write Attributes** 权限

**功能说明**

更新组织中已存在的属性。可以修改属性名称、类型、可选值列表以及应用的实体。

**请求参数**

路径参数：
- `id`（必填）：要更新的属性 UUID

请求体（必填字段）：
- `entityType`：实体类型

可选字段：
- `name`：属性名称
- `attributeType`：属性数据类型
- `stringValues`：字符串值列表
- `numberValues`：数字值列表
- `entities`：要应用此属性的实体列表

**响应**

成功时返回 200 状态码，包含更新后的属性对象及其应用的实体信息。

**使用场景**
- 修改属性名称或描述
- 添加或删除可选值
- 调整属性应用的实体范围

---

### 3.5 删除属性（Delete Attribute）

**接口信息**
- **端点**：`DELETE /attributes/{id}`
- **操作 ID**：`deleteAttribute`
- **权限要求**：需要 **Write Attributes** 权限

**功能说明**

根据 ID 删除属性，包括该属性在所有实体上的应用。这是一个不可逆操作。

**请求参数**

路径参数：
- `id`（必填）：要删除的属性 UUID

查询参数：
- `entityType`（必填）：实体类型（driver 或 asset）

**响应**

成功时返回 204 状态码，无响应内容。

**使用场景**
- 清理不再使用的属性
- 重构属性体系
- 删除错误创建的属性

**注意事项**
- 删除操作会移除该属性在所有实体上的应用
- 删除后无法恢复，请谨慎操作

---

## 四、重要概念和注意事项

### 4.1 属性类型详解

#### 4.1.1 单选（single-select）
- 允许从预定义的值列表中选择一个值
- 必须在 `stringValues` 或 `numberValues` 中定义可选值
- 适用场景：驾驶员等级、车辆类型等

#### 4.1.2 多选（multi-select）
- 允许从预定义的值列表中选择多个值
- 必须在 `stringValues` 或 `numberValues` 中定义可选值
- 适用场景：驾驶员持有的多个证书、车辆的多个功能标签

#### 4.1.3 文本（text）
- 允许输入任意文本内容
- `stringValues`、`numberValues` 和 `values` 字段为 `null`
- 适用场景：备注、描述性信息

#### 4.1.4 自由多选（freeform-multi-select）
- 允许用户自由输入多个值，不限于预定义列表
- `stringValues`、`numberValues` 和 `values` 字段为 `null`
- 适用场景：标签系统、灵活的分类

#### 4.1.5 数字（number）
- 存储数字类型的值
- 可以指定单位（unit 字段）
- 可以定义预设的数字选项
- 适用场景：载重量、油箱容量、维护成本

#### 4.1.6 日期（date）
- 存储日期值，格式为 RFC 3339（YYYY-MM-DD）
- 适用场景：证书到期日、维护日期、培训完成日期

### 4.2 实体类型（Entity Type）

#### Driver（驾驶员）
用于管理驾驶员相关的属性，例如：
- 驾驶证类型和等级
- 培训记录和证书
- 技能评级
- 工作经验年限
- 特殊资质

#### Asset（资产）
用于管理车辆或设备相关的属性，例如：
- 车辆类型和型号
- 所属部门或项目
- 维护等级
- 设备状态
- 自定义分类标签

### 4.3 外部 ID（External IDs）

`externalIds` 字段允许将 Samsara 系统中的实体与外部系统的 ID 进行映射，例如：
- `maintenanceId`：维护系统中的 ID
- `payrollId`：工资系统中的 ID
- 其他自定义的外部系统标识符

这使得 Samsara 可以与企业现有的其他系统进行集成。

### 4.4 权限管理

Attribute API 需要以下权限：

**读取权限（Read Attributes）**
- 获取单个属性
- 列出所有属性

**写入权限（Write Attributes）**
- 创建属性
- 更新属性
- 删除属性

权限在创建或编辑 API Token 时，在 **Setup & Administration** 类别下进行配置。

### 4.5 API 认证

所有 API 请求必须使用 Bearer Token 进行认证：

```
Authorization: Bearer {access_token}
```

支持的服务器端点：
- 美国：`https://api.samsara.com`
- 欧盟：`https://api.eu.samsara.com`
- 加拿大：`https://api.ca.samsara.com`

### 4.6 分页机制

列出属性接口支持基于游标的分页：
- 使用 `limit` 参数指定每页数量（最大 512）
- 使用 `after` 参数传入上一页的 `endCursor` 获取下一页
- 检查 `hasNextPage` 判断是否还有更多数据

### 4.7 数据一致性

**重要提示**：
- `text` 和 `freeform-multi-select` 类型的属性，其 `stringValues`、`numberValues` 和 `values` 字段始终为 `null`
- 其他类型的属性可以定义预设值列表
- 创建新选项时，系统会自动为其生成唯一的 ID

---

## 五、典型使用场景示例

### 5.1 驾驶员资质管理

**场景**：追踪驾驶员的商业驾照（CDL）类型

1. 创建属性：
   - `name`: "CDL License Type"
   - `entityType`: "driver"
   - `attributeType`: "single-select"
   - `stringValues`: ["Class A", "Class B", "Class C"]

2. 应用到驾驶员：
   - 在 `entities` 数组中指定驾驶员 ID
   - 为每个驾驶员设置对应的证书类型

3. 查询和报表：
   - 使用 GET 接口获取所有持有 Class A 证书的驾驶员
   - 生成合规性报告

### 5.2 车辆维护追踪

**场景**：记录车辆的下次维护日期

1. 创建属性：
   - `name`: "Next Maintenance Date"
   - `entityType`: "asset"
   - `attributeType`: "date"

2. 应用到车辆：
   - 为每辆车设置下次维护日期
   - 使用 `dateValues` 字段存储日期

3. 维护提醒：
   - 定期查询即将到期的维护日期
   - 触发维护提醒通知

### 5.3 车辆载重管理

**场景**：记录车辆的最大载重量

1. 创建属性：
   - `name`: "Max Load Capacity"
   - `entityType`: "asset"
   - `attributeType`: "number"
   - `unit`: "TON"

2. 应用到车辆：
   - 为每辆车设置最大载重量
   - 使用 `numberValues` 字段存储数值

3. 调度优化：
   - 根据载重量进行车辆调度
   - 确保不超载运输

### 5.4 多标签分类系统

**场景**：为资产添加灵活的标签系统

1. 创建属性：
   - `name`: "Asset Tags"
   - `entityType`: "asset"
   - `attributeType`: "freeform-multi-select"

2. 应用标签：
   - 用户可以为资产添加任意标签
   - 支持多个标签同时存在

3. 搜索和过滤：
   - 根据标签快速查找资产
   - 实现灵活的分类管理

---

## 六、最佳实践

### 6.1 属性设计原则

1. **命名规范**：使用清晰、描述性的属性名称
2. **类型选择**：根据实际业务需求选择合适的属性类型
3. **预设值**：为单选和多选类型提供完整的预设值列表
4. **单位标准化**：对于数字类型，统一使用标准单位

### 6.2 性能优化

1. **批量操作**：尽可能在创建属性时同时应用到多个实体
2. **分页查询**：列出属性时使用合理的 limit 值
3. **缓存策略**：对不常变化的属性定义进行缓存

### 6.3 数据管理

1. **定期审计**：定期检查和清理不再使用的属性
2. **版本控制**：重要属性的修改应记录变更历史
3. **备份策略**：定期导出属性配置作为备份

### 6.4 集成建议

1. **外部 ID 映射**：充分利用 `externalIds` 字段与其他系统集成
2. **错误处理**：实现完善的错误处理和重试机制
3. **权限最小化**：API Token 只授予必要的权限

---

## 七、总结

Attribute 对象是 Samsara 平台中用于**扩展驾驶员和资产元数据**的核心功能。它提供了：

### 核心能力
- ✅ 灵活的数据类型支持（6 种类型）
- ✅ 完整的 CRUD 操作接口
- ✅ 实体关联和批量管理
- ✅ 丰富的单位系统（数字类型）
- ✅ 外部系统集成支持

### 业务价值
- 📊 **数据标准化**：统一管理驾驶员和资产的自定义信息
- 🔍 **灵活查询**：支持基于属性的搜索和过滤
- 📈 **报表分析**：为数据分析和报表生成提供基础
- 🔗 **系统集成**：通过外部 ID 与其他系统无缝对接
- ✅ **合规管理**：追踪证书、培训、维护等合规性信息

### 适用场景
- 车队管理系统的自定义字段扩展
- 驾驶员资质和培训管理
- 车辆维护和状态追踪
- 资产分类和标签管理
- 多系统数据整合

通过合理使用 Attribute API，企业可以根据自身业务需求灵活扩展 Samsara 平台的数据模型，实现更精细化的车队管理。
