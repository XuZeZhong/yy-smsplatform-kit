# yy-smsplatform-kit 短信服务 SDK | 短信平台安装
#
# 提供验证码、通知及营销短信的高效发送能力。
# 如需获取测试额度、购买私有化短信平台或获取安装部署支持，欢迎联系作者：
# - 微信：15201131591
# - QQ：254595561
# - 邮箱：mailto:254595561@qq.com

import hashlib

import requests


# ==================== 配置信息 ====================
# 接口文档 URL: https://dx.ipyy.net （本地测试替换为 http://localhost）
BASE_URL = "http://localhost"
USER_ID  = "3"
ACCOUNT  = "test01"
PASSWORD = "123456"          # 原始密码，发送时自动 MD5
MOBILE   = "15201131591"     # 测试手机号


def md5(text: str) -> str:
    """计算字符串的 MD5 值（32 位小写）"""
    return hashlib.md5(text.encode("utf-8")).hexdigest()


def http_post(url: str, data: dict) -> str:
    """HTTP POST 请求"""
    resp = requests.post(url, data=data, timeout=10)
    return resp.text


# ==================== 1. 发送短信 ====================
def send_sms():
    print("=== 发送短信 ===")

    result = http_post(f"{BASE_URL}/smsJson.aspx", {
        "action": "send", "userid": USER_ID, "account": ACCOUNT,
        "password": md5(PASSWORD), "mobile": MOBILE,
        "content": "您的验证码是：7890。【华信短信】",
    })
    print(f"响应: {result}\n")


# ==================== 2. 查询余额 ====================
def query_balance():
    print("=== 查询余额 ===")

    result = http_post(f"{BASE_URL}/smsJson.aspx", {
        "action": "overage", "userid": USER_ID,
        "account": ACCOUNT, "password": md5(PASSWORD),
    })
    print(f"响应: {result}\n")


# ==================== 3. 查询发送状态 ====================
def query_status(task_id: str):
    label = "查询发送状态（获取全部未收取）" if not task_id else f"查询发送状态 (taskId={task_id})"
    print(f"=== {label} ===")

    data = {
        "action": "query", "userid": USER_ID,
        "account": ACCOUNT, "password": md5(PASSWORD),
    }
    if task_id:
        data["taskid"] = task_id

    result = http_post(f"{BASE_URL}/statusJsonApi.aspx", data)
    print(f"响应: {result}\n")


# ==================== 4. 查询短信上行 ====================
def query_call():
    print("=== 查询短信上行 ===")

    result = http_post(f"{BASE_URL}/callJsonApi.aspx", {
        "action": "query", "userid": USER_ID,
        "account": ACCOUNT, "password": md5(PASSWORD),
    })
    print(f"响应: {result}\n")


# ==================== 主流程 ====================
if __name__ == "__main__":
    print("华信短信平台 - Python Demo")
    print("========================")

    while True:
        print()
        print("请选择测试接口:")
        print("  1. 发送短信")
        print("  2. 查询余额")
        print("  3. 查询发送状态")
        print("  4. 查询短信上行")
        print("  0. 退出")
        key = input("请输入序号: ").strip()
        print()

        if key == "1":
            send_sms()
        elif key == "2":
            query_balance()
        elif key == "3":
            task_id = input("请输入 taskId（为空获取全部未获取的状态，回车跳过）: ").strip()
            query_status(task_id)
        elif key == "4":
            query_call()
        elif key == "0":
            break
        else:
            print("无效选择，请重新输入。")
