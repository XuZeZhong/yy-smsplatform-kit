/**
 * yy-smsplatform-kit 短信服务 SDK | 短信平台安装
 *
 * 提供验证码、通知及营销短信的高效发送能力。
 * 如需获取测试额度、购买私有化短信平台或获取安装部署支持，欢迎联系作者：
 * - 微信：15201131591
 * - QQ：254595561
 * - 邮箱：mailto:254595561@qq.com
 */

const crypto   = require('crypto');
const http     = require('http');
const https    = require('https');
const readline = require('readline');

// ==================== 配置信息 ====================
// 接口文档 URL: https://dx.ipyy.net （本地测试替换为 http://localhost）
const BASE_URL = 'http://localhost';
const USER_ID  = '3';
const ACCOUNT  = 'test01';
const PASSWORD = '123456';          // 原始密码，发送时自动 MD5
const MOBILE   = '15201131591';     // 测试手机号

/**
 * 计算字符串的 MD5 值（32 位小写）
 */
function md5(text) {
    return crypto.createHash('md5').update(text, 'utf8').digest('hex');
}

/**
 * HTTP POST 请求
 */
function httpPost(urlString, data) {
    return new Promise((resolve, reject) => {
        const urlObj   = new URL(urlString);
        const postData = new URLSearchParams(data).toString();
        const client   = urlObj.protocol === 'https:' ? https : http;

        const options = {
            hostname: urlObj.hostname,
            port:     urlObj.port,
            path:     urlObj.pathname,
            method:   'POST',
            headers: {
                'Content-Type':   'application/x-www-form-urlencoded; charset=UTF-8',
                'Content-Length': Buffer.byteLength(postData),
            },
        };

        const req = client.request(options, (res) => {
            let body = '';
            res.setEncoding('utf8');
            res.on('data', (chunk) => (body += chunk));
            res.on('end', () => resolve(body));
        });

        req.on('error', (err) => reject(err));
        req.write(postData);
        req.end();
    });
}

// ==================== 1. 发送短信 ====================
async function sendSms() {
    console.log('=== 发送短信 ===');

    const result = await httpPost(`${BASE_URL}/smsJson.aspx`, {
        action:   'send',
        userid:   USER_ID,
        account:  ACCOUNT,
        password: md5(PASSWORD),
        mobile:   MOBILE,
        content:  '您的验证码是：7890。【华信短信】',
    });

    console.log(`响应: ${result}\n`);
}

// ==================== 2. 查询余额 ====================
async function queryBalance() {
    console.log('=== 查询余额 ===');

    const result = await httpPost(`${BASE_URL}/smsJson.aspx`, {
        action:   'overage',
        userid:   USER_ID,
        account:  ACCOUNT,
        password: md5(PASSWORD),
    });

    console.log(`响应: ${result}\n`);
}

// ==================== 3. 查询发送状态 ====================
async function queryStatus(taskId) {
    const label = taskId ? `查询发送状态 (taskId=${taskId})` : '查询发送状态（获取全部未收取）';
    console.log(`=== ${label} ===`);

    const data = {
        action:   'query',
        userid:   USER_ID,
        account:  ACCOUNT,
        password: md5(PASSWORD),
    };
    if (taskId) data.taskid = taskId;

    const result = await httpPost(`${BASE_URL}/statusJsonApi.aspx`, data);

    console.log(`响应: ${result}\n`);
}

// ==================== 4. 查询短信上行 ====================
async function queryCall() {
    console.log('=== 查询短信上行 ===');

    const result = await httpPost(`${BASE_URL}/callJsonApi.aspx`, {
        action:   'query',
        userid:   USER_ID,
        account:  ACCOUNT,
        password: md5(PASSWORD),
    });

    console.log(`响应: ${result}\n`);
}

// ==================== 主流程 ====================

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout,
});

function question(prompt) {
    return new Promise((resolve) => rl.question(prompt, resolve));
}

(async function main() {
    console.log('华信短信平台 - Node.js Demo');
    console.log('========================');

    while (true) {
        console.log();
        console.log('请选择测试接口:');
        console.log('  1. 发送短信');
        console.log('  2. 查询余额');
        console.log('  3. 查询发送状态');
        console.log('  4. 查询短信上行');
        console.log('  0. 退出');
        const key = (await question('请输入序号: ')).trim();
        console.log();

        switch (key) {
            case '1': await sendSms(); break;
            case '2': await queryBalance(); break;
            case '3':
                const taskId = (await question('请输入 taskId（为空获取全部未获取的状态，回车跳过）: ')).trim();
                await queryStatus(taskId);
                break;
            case '4': await queryCall(); break;
            case '0': rl.close(); return;
            default: console.log('无效选择，请重新输入。'); break;
        }
    }
})();
