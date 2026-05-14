<?php
/**
 * yy-smsplatform-kit 短信服务 SDK | 短信平台安装
 *
 * 提供验证码、通知及营销短信的高效发送能力。
 * 如需获取测试额度、购买私有化短信平台或获取安装部署支持，欢迎联系作者：
 * - 微信：15201131591
 * - QQ：254595561
 * - 邮箱：mailto:254595561@qq.com
 */

// ==================== 配置信息 ====================
// 接口文档 URL: https://dx.ipyy.net （本地测试替换为 http://localhost）
define('BASE_URL', 'http://localhost');
define('USER_ID',  '3');
define('ACCOUNT',  'test01');
define('PASSWORD', '123456');           // 原始密码，发送时自动 MD5
define('MOBILE',   '15201131591');      // 测试手机号

/**
 * HTTP POST 请求
 */
function httpPost(string $url, array $data): string
{
    $body = http_build_query($data);
    $opts = [
        'http' => [
            'method'  => 'POST',
            'header'  => 'Content-Type: application/x-www-form-urlencoded; charset=UTF-8',
            'content' => $body,
            'timeout' => 10,
        ],
    ];

    if (function_exists('curl_init')) {
        $ch = curl_init();
        curl_setopt_array($ch, [
            CURLOPT_URL            => $url,
            CURLOPT_POST           => true,
            CURLOPT_POSTFIELDS     => $body,
            CURLOPT_RETURNTRANSFER => true,
            CURLOPT_TIMEOUT        => 10,
            CURLOPT_HTTPHEADER     => ['Content-Type: application/x-www-form-urlencoded; charset=UTF-8'],
        ]);
        $result = curl_exec($ch);
        curl_close($ch);
        return $result !== false ? $result : '';
    }

    $result = @file_get_contents($url, false, stream_context_create($opts));
    return $result !== false ? $result : '';
}

// ==================== 1. 发送短信 ====================
function sendSms(): void
{
    echo "=== 发送短信 ===" . PHP_EOL;

    $result = httpPost(BASE_URL . '/smsJson.aspx', [
        'action'   => 'send',
        'userid'   => USER_ID,
        'account'  => ACCOUNT,
        'password' => md5(PASSWORD),
        'mobile'   => MOBILE,
        'content'  => '您的验证码是：7890。【华信短信】',
    ]);

    echo "响应: " . $result . PHP_EOL . PHP_EOL;
}

// ==================== 2. 查询余额 ====================
function queryBalance(): void
{
    echo "=== 查询余额 ===" . PHP_EOL;

    $result = httpPost(BASE_URL . '/smsJson.aspx', [
        'action'   => 'overage',
        'userid'   => USER_ID,
        'account'  => ACCOUNT,
        'password' => md5(PASSWORD),
    ]);

    echo "响应: " . $result . PHP_EOL . PHP_EOL;
}

// ==================== 3. 查询发送状态 ====================
function queryStatus(string $taskId): void
{
    echo ($taskId === ''
        ? "=== 查询发送状态（获取全部未收取）===" . PHP_EOL
        : "=== 查询发送状态 (taskId={$taskId}) ===" . PHP_EOL);

    $data = [
        'action'   => 'query',
        'userid'   => USER_ID,
        'account'  => ACCOUNT,
        'password' => md5(PASSWORD),
    ];
    if ($taskId !== '') {
        $data['taskid'] = $taskId;
    }

    $result = httpPost(BASE_URL . '/statusJsonApi.aspx', $data);

    echo "响应: " . $result . PHP_EOL . PHP_EOL;
}

// ==================== 4. 查询短信上行 ====================
function queryCall(): void
{
    echo "=== 查询短信上行 ===" . PHP_EOL;

    $result = httpPost(BASE_URL . '/callJsonApi.aspx', [
        'action'   => 'query',
        'userid'   => USER_ID,
        'account'  => ACCOUNT,
        'password' => md5(PASSWORD),
    ]);

    echo "响应: " . $result . PHP_EOL . PHP_EOL;
}

// ==================== 主流程 ====================

echo "华信短信平台 - PHP Demo" . PHP_EOL;
echo "========================" . PHP_EOL;

while (true) {
    echo PHP_EOL;
    echo "请选择测试接口:" . PHP_EOL;
    echo "  1. 发送短信" . PHP_EOL;
    echo "  2. 查询余额" . PHP_EOL;
    echo "  3. 查询发送状态" . PHP_EOL;
    echo "  4. 查询短信上行" . PHP_EOL;
    echo "  0. 退出" . PHP_EOL;
    echo "请输入序号: ";
    $key = trim(fgets(STDIN));
    echo PHP_EOL;

    switch ($key) {
        case '1': sendSms(); break;
        case '2': queryBalance(); break;
        case '3':
            echo "请输入 taskId（为空获取全部未获取的状态，回车跳过）: ";
            $taskId = trim(fgets(STDIN));
            queryStatus($taskId);
            break;
        case '4': queryCall(); break;
        case '0': exit(0);
        default: echo "无效选择，请重新输入。" . PHP_EOL; break;
    }
}
