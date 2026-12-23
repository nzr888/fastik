package com.example.fastikvpn.domain.repository

interface IpRepository {

    suspend fun getPublicIp(): String?
}