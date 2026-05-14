/**
 * yy-smsplatform-kit 短信服务 SDK | 短信平台安装
 *
 * 提供验证码、通知及营销短信的高效发送能力。
 * 如需获取测试额度、购买私有化短信平台或获取安装部署支持，欢迎联系作者：
 * - 微信：15201131591
 * - QQ：254595561
 * - 邮箱：mailto:254595561@qq.com
 */

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public class SmsDemo {

    // ==================== 配置信息 ====================
    // 接口文档 URL: https://dx.ipyy.net （本地测试替换为 http://localhost）
    private static final String BASE_URL = "http://localhost";
    private static final String USER_ID  = "3";
    private static final String ACCOUNT  = "test01";
    private static final String PASSWORD = "123456";         // 原始密码，发送时自动 MD5
    private static final String MOBILE   = "15201131591";    // 测试手机号

    /** 计算字符串的 MD5 值（32 位小写） */
    private static String md5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    /** HTTP POST 请求 */
    private static String httpPost(String url, String params) throws IOException {
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");

        try (OutputStream os = conn.getOutputStream()) {
            os.write(params.getBytes(StandardCharsets.UTF_8));
        }

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
            return br.lines().collect(java.util.stream.Collectors.joining("\n"));
        }
    }

    /** URL 编码辅助 */
    private static String urlEncode(String s) {
        return URLEncoder.encode(s, StandardCharsets.UTF_8);
    }

    // ==================== 1. 发送短信 ====================
    private static void sendSms() throws IOException {
        System.out.println("=== 发送短信 ===");

        String params = String.format(
            "action=send&userid=%s&account=%s&password=%s&mobile=%s&content=%s",
            USER_ID, ACCOUNT, md5(PASSWORD), MOBILE,
            urlEncode("您的验证码是：7890。【华信短信】")
        );

        String result = httpPost(BASE_URL + "/smsJson.aspx", params);
        System.out.println("响应: " + result);
        System.out.println();
    }

    // ==================== 2. 查询余额 ====================
    private static void queryBalance() throws IOException {
        System.out.println("=== 查询余额 ===");

        String params = String.format(
            "action=overage&userid=%s&account=%s&password=%s",
            USER_ID, ACCOUNT, md5(PASSWORD)
        );

        String result = httpPost(BASE_URL + "/smsJson.aspx", params);
        System.out.println("响应: " + result);
        System.out.println();
    }

    // ==================== 3. 查询发送状态 ====================
    private static void queryStatus(String taskId) throws IOException {
        System.out.println(taskId.isEmpty()
            ? "=== 查询发送状态（获取全部未收取）==="
            : "=== 查询发送状态 (taskId=" + taskId + ") ===");

        StringBuilder sb = new StringBuilder(String.format(
            "action=query&userid=%s&account=%s&password=%s", USER_ID, ACCOUNT, md5(PASSWORD)));
        if (!taskId.isEmpty())
            sb.append("&taskid=").append(urlEncode(taskId));

        String result = httpPost(BASE_URL + "/statusJsonApi.aspx", sb.toString());
        System.out.println("响应: " + result);
        System.out.println();
    }

    // ==================== 4. 查询短信上行 ====================
    private static void queryCall() throws IOException {
        System.out.println("=== 查询短信上行 ===");

        String params = String.format(
            "action=query&userid=%s&account=%s&password=%s",
            USER_ID, ACCOUNT, md5(PASSWORD)
        );

        String result = httpPost(BASE_URL + "/callJsonApi.aspx", params);
        System.out.println("响应: " + result);
        System.out.println();
    }

    // ==================== 主流程 ====================
    public static void main(String[] args) throws Exception {
        System.out.println("华信短信平台 - Java Demo");
        System.out.println("========================");

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        while (true) {
            System.out.println();
            System.out.println("请选择测试接口:");
            System.out.println("  1. 发送短信");
            System.out.println("  2. 查询余额");
            System.out.println("  3. 查询发送状态");
            System.out.println("  4. 查询短信上行");
            System.out.println("  0. 退出");
            System.out.print("请输入序号: ");

            String key = scanner.nextLine();
            System.out.println();

            switch (key) {
                case "1": sendSms(); break;
                case "2": queryBalance(); break;
                case "3":
                    System.out.print("请输入 taskId（为空获取全部未获取的状态，回车跳过）: ");
                    String taskId = scanner.nextLine();
                    queryStatus(taskId);
                    break;
                case "4": queryCall(); break;
                case "0": return;
                default: System.out.println("无效选择，请重新输入。"); break;
            }
        }
    }
}
