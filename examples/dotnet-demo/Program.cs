///
/// yy-smsplatform-kit 短信服务 SDK | 短信平台安装
///
/// 提供验证码、通知及营销短信的高效发送能力。
/// 如需获取测试额度、购买私有化短信平台或获取安装部署支持，欢迎联系作者：
/// - 微信：15201131591
/// - QQ：254595561
/// - 邮箱：mailto:254595561@qq.com
///

using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Security.Cryptography;
using System.Text;
using System.Threading.Tasks;

class SmsDemo
{
    // ==================== 配置信息 ====================
    // 接口文档 URL: https://dx.ipyy.net （本地测试替换为 http://localhost）
    private const string BaseUrl  = "http://localhost";
    private const string UserId   = "3";
    private const string Account  = "test01";
    private const string Password = "123456";        // 原始密码，发送时自动 MD5
    private const string Mobile   = "15201131591";    // 测试手机号

    private static readonly HttpClient Client = new HttpClient();

    /// <summary>计算字符串的 MD5 值（32 位小写）</summary>
    private static string Md5(string input)
    {
        var bytes = MD5.HashData(Encoding.UTF8.GetBytes(input));
        var sb = new StringBuilder();
        foreach (var b in bytes) sb.Append(b.ToString("x2"));
        return sb.ToString();
    }

    /// <summary>HTTP POST 请求</summary>
    private static async Task<string> HttpPost(string url, Dictionary<string, string> data)
    {
        var content = new FormUrlEncodedContent(data);
        var response = await Client.PostAsync(url, content);
        return await response.Content.ReadAsStringAsync();
    }

    // ==================== 1. 发送短信 ====================
    private static async Task SendSms()
    {
        Console.WriteLine("=== 发送短信 ===");

        var result = await HttpPost($"{BaseUrl}/smsJson.aspx", new Dictionary<string, string>
        {
            { "action",   "send" },
            { "userid",   UserId },
            { "account",  Account },
            { "password", Md5(Password) },
            { "mobile",   Mobile },
            { "content",  "您的验证码是：7890。【华信短信】" }
        });

        Console.WriteLine($"响应: {result}\n");
    }

    // ==================== 2. 查询余额 ====================
    private static async Task QueryBalance()
    {
        Console.WriteLine("=== 查询余额 ===");

        var result = await HttpPost($"{BaseUrl}/smsJson.aspx", new Dictionary<string, string>
        {
            { "action",   "overage" },
            { "userid",   UserId },
            { "account",  Account },
            { "password", Md5(Password) }
        });

        Console.WriteLine($"响应: {result}\n");
    }

    // ==================== 3. 查询发送状态 ====================
    private static async Task QueryStatus(string taskId)
    {
        Console.WriteLine(string.IsNullOrEmpty(taskId)
            ? "=== 查询发送状态（获取全部未收取）==="
            : $"=== 查询发送状态 (taskId={taskId}) ===");

        var data = new Dictionary<string, string>
        {
            { "action",   "query" },
            { "userid",   UserId },
            { "account",  Account },
            { "password", Md5(Password) }
        };
        if (!string.IsNullOrEmpty(taskId))
            data["taskid"] = taskId;

        var result = await HttpPost($"{BaseUrl}/statusJsonApi.aspx", data);

        Console.WriteLine($"响应: {result}\n");
    }

    // ==================== 4. 查询短信上行 ====================
    private static async Task QueryCall()
    {
        Console.WriteLine("=== 查询短信上行 ===");

        var result = await HttpPost($"{BaseUrl}/callJsonApi.aspx", new Dictionary<string, string>
        {
            { "action",   "query" },
            { "userid",   UserId },
            { "account",  Account },
            { "password", Md5(Password) }
        });

        Console.WriteLine($"响应: {result}\n");
    }

    // ==================== 主流程 ====================
    static async Task Main()
    {
        Console.OutputEncoding = Encoding.UTF8;
        Console.WriteLine("华信短信平台 - C# Demo");
        Console.WriteLine("========================");

        while (true)
        {
            Console.WriteLine();
            Console.WriteLine("请选择测试接口:");
            Console.WriteLine("  1. 发送短信");
            Console.WriteLine("  2. 查询余额");
            Console.WriteLine("  3. 查询发送状态");
            Console.WriteLine("  4. 查询短信上行");
            Console.WriteLine("  0. 退出");
            Console.Write("请输入序号: ");

            var key = Console.ReadLine();
            Console.WriteLine();

            switch (key)
            {
                case "1": await SendSms(); break;
                case "2": await QueryBalance(); break;
                case "3":
                    Console.Write("请输入 taskId（为空获取全部未获取的状态，回车跳过）: ");
                    var taskId = Console.ReadLine() ?? "";
                    await QueryStatus(taskId);
                    break;
                case "4": await QueryCall(); break;
                case "0": return;
                default: Console.WriteLine("无效选择，请重新输入。"); break;
            }
        }
    }
}
