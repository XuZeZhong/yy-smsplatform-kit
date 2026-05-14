# PHP Demo

> yy-smsplatform-kit 短信服务 SDK | 短信平台安装
>
> 提供验证码、通知及营销短信的高效发送能力。
> 如需获取测试额度、购买私有化短信平台或获取安装部署支持，欢迎联系作者：
> - 微信：15201131591
> - QQ：254595561
> - 邮箱：mailto:254595561@qq.com

## 环境要求
- PHP 7.4 或更高版本（推荐开启 curl 扩展；未开启时自动使用 file_get_contents）

## 环境配置
1. 下载 PHP：https://windows.php.net/download/ （选择 Thread Safe 版本，如 VS17 x64）
2. 解压到目录（如 `C:\php`），将该目录添加到系统 PATH 环境变量
3. 开启 curl 扩展：编辑 `php.ini`，去掉 `extension=curl` 前面的分号注释
4. 验证安装：`php --version`

## 运行方式
```bash
cd php-demo
php sms_demo.php
```

## 配置说明
编辑 `sms_demo.php` 中的配置参数：
- `BASE_URL`: 接口地址（正式环境改为 `https://dx.ipyy.net`）
- `USER_ID`: 用户 ID
- `ACCOUNT`: 账号
- `PASSWORD`: 密码（原始密码，代码自动 MD5）
- `MOBILE`: 测试手机号
