#!/bin/bash
# ============================================
# 华信短信平台 - curl 直接调用示例
# 无需 SDK，直接用 curl 调用 API 接口
# ============================================

# 接口文档 URL: https://dx.ipyy.net （本地测试替换为 http://localhost）
BASE_URL="http://localhost"
USER_ID="3"
ACCOUNT="test01"
PASSWORD="e10adc3949ba59abbe56e057f20f883e"   # MD5(123456)
MOBILE="15201131591"

# -------------------------------------------
# 1. 发送短信
# -------------------------------------------
echo "=== 发送短信 ==="
curl -X POST "${BASE_URL}/smsJson.aspx" \
  -H "Content-Type: application/x-www-form-urlencoded; charset=UTF-8" \
  -d "action=send&userid=${USER_ID}&account=${ACCOUNT}&password=${PASSWORD}&mobile=${MOBILE}&content=%E6%82%A8%E7%9A%84%E9%AA%8C%E8%AF%81%E7%A0%81%E6%98%AF%EF%BC%9A7890%E3%80%82%E3%80%90%E5%8D%8E%E4%BF%A1%E7%9F%AD%E4%BF%A1%E3%80%91"

# -------------------------------------------
# 2. 查询余额
# -------------------------------------------
echo -e "\n=== 查询余额 ==="
curl -X POST "${BASE_URL}/smsJson.aspx" \
  -H "Content-Type: application/x-www-form-urlencoded; charset=UTF-8" \
  -d "action=overage&userid=${USER_ID}&account=${ACCOUNT}&password=${PASSWORD}"

# -------------------------------------------
# 3. 查询发送状态
# -------------------------------------------
echo -e "\n=== 查询发送状态 ==="
curl -X POST "${BASE_URL}/statusJsonApi.aspx" \
  -H "Content-Type: application/x-www-form-urlencoded; charset=UTF-8" \
  -d "action=query&userid=${USER_ID}&account=${ACCOUNT}&password=${PASSWORD}&taskid=000000"
