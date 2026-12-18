package com.tianjizi.app.config

/** 生成内核配置: 双规则源 + DNS 分流 + 自动选优。界面不暴露内核名。 */
object ConfigBuilder {
    fun build(subscriptionUrl: String): String = """
        mixed-port: 7890
        mode: rule
        log-level: info
        ipv6: false
        dns:
          enable: true
          enhanced-mode: fake-ip
          nameserver: [223.5.5.5, 119.29.29.29]
          fallback: [https://dns.google/dns-query, https://cloudflare-dns.com/dns-query]
          nameserver-policy:
            "geosite:cn": [223.5.5.5, 119.29.29.29]
        proxy-providers:
          subscription:
            type: http
            url: "$subscriptionUrl"
            interval: 3600
            health-check: { enable: true, interval: 300, url: https://www.gstatic.com/generate_204 }
        proxy-groups:
          - { name: 自动选优, type: url-test, use: [subscription], interval: 300, tolerance: 50 }
          - { name: 故障转移, type: fallback, use: [subscription], interval: 300 }
          - { name: 节点选择, type: select, proxies: [自动选优, 故障转移, DIRECT] }
        rule-providers:
          acl4ssr-reject: { type: http, behavior: domain, format: text, interval: 86400,
            url: "https://raw.githubusercontent.com/ACL4SSR/ACL4SSR/master/Clash/BanAD.list", path: ./rules/acl4ssr-reject.list }
          acl4ssr-direct: { type: http, behavior: domain, format: text, interval: 86400,
            url: "https://raw.githubusercontent.com/ACL4SSR/ACL4SSR/master/Clash/ChinaDomain.list", path: ./rules/acl4ssr-direct.list }
          acl4ssr-proxy: { type: http, behavior: domain, format: text, interval: 86400,
            url: "https://raw.githubusercontent.com/ACL4SSR/ACL4SSR/master/Clash/ProxyGFWlist.list", path: ./rules/acl4ssr-proxy.list }
        rules:
          - RULE-SET,acl4ssr-reject,REJECT
          - RULE-SET,acl4ssr-direct,DIRECT
          - GEOIP,CN,DIRECT
          - RULE-SET,acl4ssr-proxy,节点选择
          - MATCH,节点选择
    """.trimIndent()
}
