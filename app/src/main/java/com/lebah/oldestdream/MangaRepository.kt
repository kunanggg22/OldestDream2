package com.lebah.oldestdream
class MangaRepository {

    suspend fun getChapterImages(chapterId: String): List<String> {

        val response = RetrofitClient.api.getChapterDetail(chapterId)

        val baseUrl = response.data.base_url
        val path = response.data.chapter.path
        val files = response.data.chapter.data

        return files.map { "$baseUrl$path$it" }
    }
}