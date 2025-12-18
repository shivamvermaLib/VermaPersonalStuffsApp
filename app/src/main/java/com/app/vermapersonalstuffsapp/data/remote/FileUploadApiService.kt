package com.app.vermapersonalstuffsapp.data.remote

import com.app.vermapersonalstuffsapp.BuildConfig
import com.app.vermapersonalstuffsapp.data.remote.dto.AuthChallengeRequestDto
import com.app.vermapersonalstuffsapp.data.remote.dto.AuthChallengeResponseDto
import com.app.vermapersonalstuffsapp.data.remote.dto.AuthVerifyRequestDto
import com.app.vermapersonalstuffsapp.data.remote.dto.AuthVerifyResponseDto
import com.app.vermapersonalstuffsapp.data.remote.dto.FilesListResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import javax.inject.Inject

class FileUploadApiService @Inject constructor(
    private val httpClient: HttpClient,
) {

    suspend fun authChallenge(deviceId: String): AuthChallengeResponseDto {
        return httpClient.post("${BuildConfig.BASE_URL}/auth/challenge") {
            contentType(ContentType.Application.Json)
            setBody(AuthChallengeRequestDto(deviceId = deviceId))
        }.body()
    }

    suspend fun authVerify(deviceId: String, responseHash: String): AuthVerifyResponseDto {
        return httpClient.post("${BuildConfig.BASE_URL}/auth/verify") {
            contentType(ContentType.Application.Json)
            setBody(AuthVerifyRequestDto(deviceId = deviceId, responseHash = responseHash))
        }.body()
    }

    suspend fun authRevoke(token: String) {
        httpClient.post("${BuildConfig.BASE_URL}/auth/revoke") {
            header("X-API-Key", token)
            contentType(ContentType.Application.Json)
        }
    }

    suspend fun getFiles(
        token: String,
        type: String? = null,
        search: String? = null,
        sortBy: String? = null,
        sortOrder: String? = null,
        filterBy: String? = null,
        limit: Int? = null,
        offset: Int? = null,
    ): FilesListResponseDto {
        return httpClient.get("${BuildConfig.BASE_URL}/api/files") {
            header("X-API-Key", token)

            if (!type.isNullOrBlank()) url.parameters.append("type", type)
            if (!search.isNullOrBlank()) url.parameters.append("search", search)
            if (!sortBy.isNullOrBlank()) url.parameters.append("sortBy", sortBy)
            if (!sortOrder.isNullOrBlank()) url.parameters.append("sortOrder", sortOrder)
            if (!filterBy.isNullOrBlank()) url.parameters.append("filterBy", filterBy)
            if (limit != null) url.parameters.append("limit", limit.toString())
            if (offset != null) url.parameters.append("offset", offset.toString())
        }.body()
    }
}
