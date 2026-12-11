package com.example.logiroute.data.remote.retry

import io.github.jan.supabase.postgrest.exception.PostgrestRestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.http.HttpStatusCode
import java.io.IOException

fun isRetryable(error: Throwable): Boolean {
    return when (error) {
        is PostgrestRestException -> {
            val status = error.response.status

            status == HttpStatusCode.ServiceUnavailable ||
                    status == HttpStatusCode.GatewayTimeout
        }

        is HttpRequestTimeoutException, is IOException -> true
        else -> false
    }
}