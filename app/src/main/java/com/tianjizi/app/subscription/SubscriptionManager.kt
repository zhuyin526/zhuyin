package com.tianjizi.app.subscription

/** 订阅导入与自动更新: 链接 / 二维码 / 剪贴板 */
class SubscriptionManager {
    fun importUrl(url: String): Boolean = url.startsWith("http")
}
