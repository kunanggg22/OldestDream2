package com.lebah.oldestdream
interface ApiService {

    @GET("v1/chapter/detail/{chapterId}")
    suspend fun getChapterDetail(
        @Path("chapterId") chapterId: String
    ): ChapterDetailResponse
}