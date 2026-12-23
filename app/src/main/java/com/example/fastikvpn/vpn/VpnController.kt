package com.example.fastikvpn.vpn

import android.content.Context
import androidx.core.content.ContextCompat
import com.example.fastikvpn.core.model.ConnectionState
import com.example.fastikvpn.core.model.VpnError
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton
import com.example.fastikvpn.core.model.SessionStats

@Singleton
class VpnController @Inject constructor(
    @ApplicationContext private val context: Context,
    private val statusHolder: VpnStatusHolder,
    private val xrayCore: XrayCore
) {

    val state: StateFlow<ConnectionState> = statusHolder.state

    val serverAddress: StateFlow<String?> = statusHolder.serverAddress

    val error: StateFlow<VpnError?> = statusHolder.error

    val sessionStats: StateFlow<SessionStats> = statusHolder.sessionStats

    fun connect() {
        
        statusHolder.clearError()
        ContextCompat.startForegroundService(context, FastikVpnService.startIntent(context))
    }

    fun disconnect() {
        context.startService(FastikVpnService.stopIntent(context))
    }

    fun clearError() {
        statusHolder.clearError()
    }

    suspend fun measurePing(): Result<Int> = withContext(Dispatchers.IO) {
        runCatching { xrayCore.measureDelay(PING_URL).toInt() }
    }

    private companion object {
        
        const val PING_URL = "https://www.gstatic.com/generate_204"
    }
}