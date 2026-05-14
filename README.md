# yy-smsplatform-kit · 短信平台 SDK

> **接入短信平台demo、sdk；验证码、通知、营销短信，短信平台。
> **短信发送，稳定可靠** —— 提供验证码、通知、营销短信的高效发送能力，支持多语言 SDK 快速接入，同时承接短信平台私有化部署。

---

## 为什么选择我们？

- **多语言 SDK**：覆盖 C# (.NET)、Java、Python、Go、PHP、Node.js，开箱即用
- **接口简洁**：标准 HTTP POST，返回 JSON，三分钟完成接入
- **高可用**：支持高并发发送，到达率 99% 以上，状态报告实时可查
- **私有化部署**：支持将完整短信平台部署到客户自有服务器，数据安全可控
- **价格优势**：短信低至 **X 分/条**，量大更优惠，支持充值套餐

> 需要购买短信额度，或想拥有自己专属的私有化短信平台？
> 欢迎联系商务获取报价与测试额度。

---

## 平台能力

| 能力 | 说明 |
|------|------|
| 验证码短信 | 注册登录、身份验证，秒级到达 |
| 通知短信 | 订单状态、物流更新、系统告警 |
| 营销短信 | 促销活动、会员关怀、新品推广 |
| 查询余额 | 实时查看账户剩余短信条数 |
| 发送状态 | 查询短信下发状态，支持按 taskId 精确查或全量查 |
| 短信上行 | 查询用户回复的短信内容 |

---

## 快速开始

### 1. 选择语言

根据你的技术栈，进入对应 Demo 目录，修改配置后直接运行：

| 语言 | 目录 | 运行命令 |
|------|------|----------|
| C# (.NET) | `examples/dotnet-demo/` | `dotnet run` |
| Java | `examples/java-demo/` | `javac -encoding UTF-8 SmsDemo.java && java SmsDemo` |
| Python | `examples/python-demo/` | `pip install -r requirements.txt && python sms_demo.py` |
| Go | `examples/go-demo/` | `go run main.go` |
| PHP | `examples/php-demo/` | `php sms_demo.php` |
| Node.js | `examples/nodejs-demo/` | `node sms_demo.js` |

### 2. 配置参数

修改 Demo 代码中的配置信息：

```
测试地址: http://localhost
正式地址: https://dx.ipyy.net

userId  = 3
account = test01
password= 123456    （原始密码，代码自动 MD5）
mobile  = 15201131591
```

### 3. 运行测试

交互式菜单选择要测试的接口，支持：
1. 发送短信
2. 查询余额
3. 查询发送状态
4. 查询短信上行

---

## 接口一览

| 接口 | 地址 | 说明 |
|------|------|------|
| 发送短信 | `/smsJson.aspx` | action=send |
| 查询余额 | `/smsJson.aspx` | action=overage |
| 查询发送状态 | `/statusJsonApi.aspx` | action=query, taskid 可选（为空获取全部未收取） |
| 查询短信上行 | `/callJsonApi.aspx` | action=query |

> 详细参数请参阅 [`docs/API接口参数说明.txt`](docs/API接口参数说明.txt)

---

## 项目结构

```
yy-smsplatform-kit/
├── docs/                           # 接口文档
│   ├── 华信短信平台接口文档.doc
│   └── API接口参数说明.txt
├── sdks/                           # 各语言 SDK 源码
│   ├── dotnet/    ├── java/    ├── python/
│   ├── go/        ├── php/     └── nodejs/
├── examples/                       # 各语言可运行的 Demo
│   ├── dotnet-demo/  ├── java-demo/  ├── python-demo/
│   ├── go-demo/      ├── php-demo/   ├── nodejs-demo/
│   └── curl-examples.sh
├── resources/                      # 短信模板等运营资源
├── deployment/                     # 私有化部署配置
├── README.md
├── LICENSE
└── CLAUDE.md
```

---

## 商务合作

我们提供 **短信发送服务** 和 **短信平台私有化部署** 两类产品：

| 产品 | 适用场景 |
|------|----------|
| **短信发送** | 适合已有系统，只需 API 接入即可发送短信 |
| **平台私有化部署** | 适合需要独立运营、数据不外传的企业，一次性买断 |

如需获取测试额度、购买正式服务，或者咨询私有化部署方案，欢迎联系：

- **微信**：15201131591
- **QQ**：254595561
- **邮箱**：254595561@qq.com
