# CLAUDE.md — 开发指引

## 接口文档来源
- `docs/华信短信平台接口文档.doc` 是权威 API 文档，所有 Demo 和 SDK 均据此实现。
- `docs/API接口参数说明.txt` 提供测试地址、账号及各接口参数速查。

## Demo 覆盖语言（examples/ 目录）
dotnet C# / Java / Python / Go / PHP / Node.js

## 命名规范
- 文件名全小写，内部变量/方法按各自语言规范命名。

## 测试账号
本地测试地址 `http://localhost`，正式环境 `https://dx.ipyy.net`。
测试参数: userId=3, account=test01, password=123456, mobile=15201131591

## 目录结构
```
yy-smsplatform-kit/
├── docs/               # 接口文档
├── sdks/               # 各语言 SDK
├── examples/           # 各语言 Demo
├── resources/          # 模板、图片
├── deployment/         # docker-compose 部署
├── README.md
├── LICENSE
└── CLAUDE.md
```
