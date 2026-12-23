package com.example.fastikvpn.core.model

data class SessionStats(
    
    val uploadBytes: Long = 0,

    val downloadBytes: Long = 0,

    val uploadSpeed: Long = 0,

    val downloadSpeed: Long = 0,

    val elapsedSeconds: Long = 0
) {
    companion object {
        
        val EMPTY = SessionStats()
    }
}