# Java Demo

> yy-smsplatform-kit 短信服务 SDK | 短信平台安装
>
> 提供验证码、通知及营销短信的高效发送能力。
> 如需获取测试额度、购买私有化短信平台或获取安装部署支持，欢迎联系作者：
> - 微信：15201131591
> - QQ：254595561
> - 邮箱：mailto:254595561@qq.com

## 环境要求
- JDK 8 或更高版本

## 环境配置
1. 下载 JDK：https://adoptium.net/zh-CN/download/ （推荐 Eclipse Temurin）
2. 运行安装程序，默认安装即可
3. 验证安装：`java -version` 和 `javac -version`

## 运行方式
```bash
cd java-demo
javac -encoding UTF-8 SmsDemo.java
java SmsDemo
```

## 配置说明
编辑 `SmsDemo.java` 中的配置参数：
- `BASE_URL`: 接口地址（正式环境改为 `https://dx.ipyy.net`）
- `USER_ID`: 用户 ID
- `ACCOUNT`: 账号
- `PASSWORD`: 密码（原始密码，代码自动 MD5）
- `MOBILE`: 测试手机号
