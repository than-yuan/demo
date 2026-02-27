# Alert Configuration 文档

## 概述

本文档介绍 `postconfigurations.md` 文件的作用、业务对象以及相关属性。

## postconfigurations.md 文档作用

`postconfigurations.md` 是 Samsara API 的告警配置创建接口文档,主要用于:

1. **创建告警配置**: 通过 POST `/alerts/configurations` 接口创建新的告警配置
2. **API 参考文档**: 提供完整的 OpenAPI 3.0.1 规范定义,包括请求体结构、响应格式、错误处理等
3. **开发者指南**: 为开发者提供如何使用该接口的详细说明,包括认证方式、速率限制、权限要求等

### 接口基本信息

- **接口路径**: `/alerts/configurations`
- **请求方法**: POST
- **速率限制**: 100 请求/分钟
- **所需权限**: API Token 需要选择 "Write Alerts" 权限
- **认证方式**: Bearer Token

## 业务对象

该文档的核心业务对象是 **Alert Configuration (告警配置)**,用于定义车队管理系统中的告警规则和响应行为。

### 业务对象说明

Alert Configuration 是一个完整的告警配置实体,用于:
- 监控车辆、资产、驾驶员等对象的特定事件或状态
- 定义触发告警的条件和阈值
- 配置告警触发后的响应动作(如通知、Webhook、Slack 消息等)
- 设置告警的生效时间范围和作用域

## 主要属性

Alert Configuration 对象包含以下核心属性:

### 1. **name** (string)
- **描述**: 告警配置的自定义名称
- **示例**: "My Harsh Event Alert"
- **必填**: 是

### 2. **isEnabled** (boolean)
- **描述**: 告警是否启用
- **默认值**: true
- **示例**: true
- **必填**: 否

### 3. **actions** (array)
- **描述**: 告警触发时执行的动作数组
- **必填**: 是
- **子属性**:
  - **actionTypeId** (integer): 动作类型 ID
    - 1: 通知(邮件、短信、Samsara Fleet Push)
    - 3: 仪表板通知
    - 4: Webhook
    - 5: 驾驶员应用推送(Beta)
    - 6: Slack
  - **actionParams** (object): 动作类型特定的参数
    - **recipients**: 接收者列表(用于通知类型)
      - userId: 用户 ID
      - contactId: 联系人 ID
      - roleId: 角色 ID
      - type: 接收者类型(user/contact/role)
      - notificationTypes: 通知方式(push/sms/email)
    - **webhooks**: Webhook 配置
      - webhookIds: Webhook ID 数组
      - payloadType: 负载类型(legacy/enriched)
    - **driverAppNotification**: 驾驶员应用通知设置
      - inAppNotificationOptions: 应用内通知选项
      - pushNotificationOptions: 推送通知选项

### 4. **triggers** (array)
- **描述**: 触发告警的条件数组
- **必填**: 是
- **支持的触发器类型**:
  - **ambientTemperature**: 环境温度
    - temperatureCelcius: 温度阈值(摄氏度)
    - operation: 比较操作(GREATER/LESS/INSIDE_RANGE/OUTSIDE_RANGE)
    - minDurationMilliseconds: 最小持续时间(毫秒)
    - cargoIsFull: 货物是否满载
    - doorsAreClosed: 门是否关闭
  - **cellSignalLoss**: 蜂窝信号丢失
    - minDurationMilliseconds: 最小持续时间
  - **defLevel**: DEF 液位
    - defLevelPercent: DEF 百分比阈值
    - operation: 比较操作(GREATER/LESS)
    - minDurationMilliseconds: 最小持续时间
  - 以及其他多种触发器类型(如严重驾驶事件、速度超限、怠速、地理围栏等)

### 5. **scope** (object)
- **描述**: 告警应用的作用域,定义告警适用于哪些对象
- **必填**: 是
- **子属性**:
  - **all** (boolean): 是否应用于所有适用对象
  - **assets** (array): 资产列表
    - assetId: 资产 ID
    - assetType: 资产类型(vehicle/trailer/equipment/unpowered/uncategorized)
  - **drivers** (array): 驾驶员列表
    - driverId: 驾驶员 ID
  - **tags** (array): 标签列表
    - tagId: 标签 ID
  - **vehicles** (array): 车辆列表
    - vehicleId: 车辆 ID

### 6. **operationalSettings** (object)
- **描述**: 告警的运行时间设置
- **必填**: 否
- **子属性**:
  - **timeRangeType** (string): 时间范围类型
    - activeBetween: 在指定时间范围内激活
    - inactiveBetween: 在指定时间范围内不激活
  - **timeRanges** (array): 时间范围数组
    - daysOfWeek: 星期几(MONDAY/TUESDAY/WEDNESDAY/THURSDAY/FRIDAY/SATURDAY/SUNDAY)
    - startTime: 开始时间(24小时格式,如 "11:00")
    - endTime: 结束时间(24小时格式,如 "20:00")
    - timezone: 时区(IANA 时区数据库格式,如 "America/Los_Angeles")

### 7. **externalIds** (object)
- **描述**: 外部 ID 映射,用于与外部系统集成
- **类型**: key-value 对象
- **必填**: 否

## 响应结构

成功创建告警配置后,API 返回完整的告警配置对象,包括:
- 系统生成的 `id`: 告警配置的唯一标识符
- 所有请求中提交的配置信息
- 创建时间戳等元数据

## 使用场景

该接口适用于以下场景:
1. 创建车辆超速告警
2. 设置驾驶员严重驾驶行为监控
3. 配置资产温度异常告警
4. 建立地理围栏进出告警
5. 监控车辆怠速时间
6. 跟踪车辆维护提醒
7. 其他车队管理相关的告警需求

## 注意事项

1. 使用该接口需要在 API Token 中启用 "Write Alerts" 权限
2. 速率限制为 100 请求/分钟
3. 必须使用 HTTPS 和 Bearer Token 认证
4. 欧盟客户需使用 `https://api.eu.samsara.com` 端点
5. 不同的触发器类型和动作类型有各自特定的必填参数要求
