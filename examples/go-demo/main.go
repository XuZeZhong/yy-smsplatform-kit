// yy-smsplatform-kit 短信服务 SDK | 短信平台安装
//
// 提供验证码、通知及营销短信的高效发送能力。
// 如需获取测试额度、购买私有化短信平台或获取安装部署支持，欢迎联系作者：
// - 微信：15201131591
// - QQ：254595561
// - 邮箱：mailto:254595561@qq.com

package main

import (
	"bufio"
	"crypto/md5"
	"encoding/hex"
	"fmt"
	"io"
	"net/http"
	"net/url"
	"os"
	"strings"
)

// ==================== 配置信息 ====================
// 接口文档 URL: https://dx.ipyy.net （本地测试替换为 http://localhost）
const (
	baseUrl  = "http://localhost"
	userId   = "3"
	account  = "test01"
	password = "123456"          // 原始密码，发送时自动 MD5
	mobile   = "15201131591"     // 测试手机号
)

// md5Hash 计算字符串的 MD5 值（32 位小写）
func md5Hash(text string) string {
	h := md5.Sum([]byte(text))
	return hex.EncodeToString(h[:])
}

// httpPost 发送 POST 请求
func httpPost(apiUrl string, data url.Values) string {
	resp, err := http.Post(apiUrl, "application/x-www-form-urlencoded; charset=utf-8",
		strings.NewReader(data.Encode()))
	if err != nil {
		return fmt.Sprintf("请求失败: %v", err)
	}
	defer resp.Body.Close()

	body, _ := io.ReadAll(resp.Body)
	return string(body)
}

// ==================== 1. 发送短信 ====================
func sendSms() {
	fmt.Println("=== 发送短信 ===")

	data := url.Values{
		"action":   {"send"},
		"userid":   {userId},
		"account":  {account},
		"password": {md5Hash(password)},
		"mobile":   {mobile},
		"content":  {"您的验证码是：7890。【华信短信】"},
	}

	result := httpPost(baseUrl+"/smsJson.aspx", data)
	fmt.Println("响应:", result)
	fmt.Println()
}

// ==================== 2. 查询余额 ====================
func queryBalance() {
	fmt.Println("=== 查询余额 ===")

	data := url.Values{
		"action":   {"overage"},
		"userid":   {userId},
		"account":  {account},
		"password": {md5Hash(password)},
	}

	result := httpPost(baseUrl+"/smsJson.aspx", data)
	fmt.Println("响应:", result)
	fmt.Println()
}

// ==================== 3. 查询发送状态 ====================
func queryStatus(taskId string) {
	if taskId == "" {
		fmt.Println("=== 查询发送状态（获取全部未收取）===")
	} else {
		fmt.Printf("=== 查询发送状态 (taskId=%s) ===\n", taskId)
	}

	data := url.Values{
		"action":   {"query"},
		"userid":   {userId},
		"account":  {account},
		"password": {md5Hash(password)},
	}
	if taskId != "" {
		data["taskid"] = []string{taskId}
	}

	result := httpPost(baseUrl+"/statusJsonApi.aspx", data)
	fmt.Println("响应:", result)
	fmt.Println()
}

// ==================== 4. 查询短信上行 ====================
func queryCall() {
	fmt.Println("=== 查询短信上行 ===")

	data := url.Values{
		"action":   {"query"},
		"userid":   {userId},
		"account":  {account},
		"password": {md5Hash(password)},
	}

	result := httpPost(baseUrl+"/callJsonApi.aspx", data)
	fmt.Println("响应:", result)
	fmt.Println()
}

// ==================== 主流程 ====================
func main() {
	fmt.Println("华信短信平台 - Go Demo")
	fmt.Println("========================")

	reader := bufio.NewReader(os.Stdin)
	for {
		fmt.Println()
		fmt.Println("请选择测试接口:")
		fmt.Println("  1. 发送短信")
		fmt.Println("  2. 查询余额")
		fmt.Println("  3. 查询发送状态")
		fmt.Println("  4. 查询短信上行")
		fmt.Println("  0. 退出")
		fmt.Print("请输入序号: ")
		key, _ := reader.ReadString('\n')
		key = strings.TrimSpace(key)
		fmt.Println()

		switch key {
		case "1":
			sendSms()
		case "2":
			queryBalance()
		case "3":
			fmt.Print("请输入 taskId（为空获取全部未获取的状态，回车跳过）:  ")
			taskId, _ := reader.ReadString('\n')
			taskId = strings.TrimSpace(taskId)
			queryStatus(taskId)
		case "4":
			queryCall()
		case "0":
			return
		default:
			fmt.Println("无效选择，请重新输入。")
		}
	}
}
