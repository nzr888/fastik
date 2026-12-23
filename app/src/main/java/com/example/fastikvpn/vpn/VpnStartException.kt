package com.example.fastikvpn.vpn

import com.example.fastikvpn.core.model.VpnError

class VpnStartException(
    val error: VpnError,
    cause: Throwable? = null
) : Exception(cause?.message, cause)