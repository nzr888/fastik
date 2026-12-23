package com.example.fastikvpn.data.source

import com.example.fastikvpn.BuildConfig
import com.example.fastikvpn.data.vless.VlessLinkParser
import com.example.fastikvpn.domain.model.VlessConfig
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TestVlessSource @Inject constructor(
    private val parser: VlessLinkParser
) {

    fun getConfig(): Result<VlessConfig> {
        val link = BuildConfig.VLESS_TEST_LINK

        if (link.isBlank()) {
            return Result.failure(
                IllegalStateException(
                    "VLESS_TEST_LINK пустой. Добавь ссылку в local.properties: VLESS_TEST_LINK=vless://..."
                )
            )
        }

        return parser.parse(link)
    }
}
