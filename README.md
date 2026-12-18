# 天机子 (TianJiZi) — 安卓代理软件设计

品牌: 天机子。界面、包名、通知、日志中不出现 clash 字样。
包名: com.tianjizi.app

## 定位
面向直播/跨境用户的智能分流代理: 国内直连、国外代理、广告拦截、晚高峰自动选优。

## 核心架构
- UI: Kotlin + Jetpack Compose, 深蓝墨色 + 鎏金, 罗盘/太极视觉
- VPN: Android VpnService (TUN), 分应用代理, IPv6 防泄露开关
- 内核: mihomo core (以 native library 集成, 界面不暴露内核名)
- 协议: Shadowsocks / VMess / VLESS / Trojan / Hysteria2 / TUIC / WireGuard
- 订阅: 链接导入、二维码、剪贴板, 自动更新订阅 (可设间隔)
- 节点: 延迟测速、自动选优 (url-test)、故障转移 (fallback)、负载均衡
- DNS: 分流解析, 国内阿里/腾讯, 国外 DoH, 防污染防泄露, fake-ip 可选

## 规则集 (双源, 自动更新)
1. ACL4SSR: https://github.com/ACL4SSR/ACL4SSR
   - 用途: 去广告、国内直连、国外代理、流媒体分流
2. Hawaiine/mihomo-rules: https://github.com/Hawaiine/mihomo-rules
   - 用途: RULE-SET 日更, DNS 分流, 全球直连, 多地区节点分组

### 自动更新机制
- WorkManager 每日定时任务 (默认凌晨, 仅 Wi-Fi 可选)
- ETag / Last-Modified 校验, 无变化不下载
- 下载到临时文件 -> 校验格式与条数 -> 原子替换 -> 热重载规则
- 更新失败保留旧规则, 界面显示上次成功时间与版本号
- 设置页可手动"立即更新规则", 可切换规则源: 双源合并 / 仅 ACL4SSR / 仅 mihomo-rules
- 规则优先级: 自定义规则 > 去广告 > 国内直连 > 流媒体 > 国外代理 > 兜底

## 界面设计
- 首页: 太极罗盘开关 (一键连接), 当前节点, 延迟, 上下行速率, 模式切换 (规则/全局/直连)
- 节点页: 按地区分组 (日本/台湾/美国/香港/柬埔寨/越南), 延迟色标, 一键测速
- 规则页: 规则源状态, 上次更新, 立即更新, 自定义规则编辑
- 我的: 订阅管理, 分应用代理, DNS 设置, 日志, 关于

## 图标
深蓝圆角底 + 鎏金罗盘刻度 + 太极 + 天机子金字。见 icon-1024.png

## 工程结构
app/src/main/java/com/tianjizi/app/
  MainActivity.kt        Compose 入口与首页
  vpn/TianJiVpnService.kt VpnService
  rules/RuleUpdater.kt   双源规则自动更新 (WorkManager)
  rules/RuleSources.kt   规则源定义
