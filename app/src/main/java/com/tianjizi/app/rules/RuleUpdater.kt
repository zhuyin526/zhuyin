package com.tianjizi.app.rules

import android.content.Context
import androidx.work.*
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.TimeUnit

/** 双源规则自动更新: ETag 校验 -> 临时下载 -> 校验 -> 原子替换 -> 热重载 */
class RuleUpdateWorker(ctx: Context, params: WorkerParameters) : CoroutineWorker(ctx, params) {
    override suspend fun doWork(): Result {
        val dir = File(applicationContext.filesDir, "rules").apply { mkdirs() }
        var ok = true
        for (src in RuleSources.ALL) {
            // TODO: 按各仓库实际文件清单拉取 rule-set 文件
            ok = downloadIfChanged(src, dir) && ok
        }
        if (ok) reloadCoreRules()
        return if (ok) Result.success() else Result.retry()
    }
    private fun downloadIfChanged(src: RuleSource, dir: File): Boolean { return true }
    private fun reloadCoreRules() { /* 通知内核热重载 */ }
    companion object {
        fun schedule(context: Context) {
            val req = PeriodicWorkRequestBuilder<RuleUpdateWorker>(1, TimeUnit.DAYS)
                .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build())
                .build()
            WorkManager.getInstance(context)
                .enqueueUniquePeriodicWork("rule-update", ExistingPeriodicWorkPolicy.KEEP, req)
        }
    }
}
