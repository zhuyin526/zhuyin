package com.tianjizi.app.rules

data class RuleSource(val name: String, val repo: String, val branch: String)

object RuleSources {
    val ACL4SSR = RuleSource("ACL4SSR", "ACL4SSR/ACL4SSR", "master")
    val MIHOMO_RULES = RuleSource("mihomo-rules", "Hawaiine/mihomo-rules", "main")
    val ALL = listOf(ACL4SSR, MIHOMO_RULES)
    fun rawUrl(s: RuleSource, path: String) =
        "https://raw.githubusercontent.com/${s.repo}/${s.branch}/$path"
}
