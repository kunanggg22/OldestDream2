package com.lebah.oldestdream
data class ChapterDetailResponse(
    val data: ChapterData
)

data class ChapterData(
    val base_url: String,
    val chapter: ChapterImages
)

data class ChapterImages(
    val path: String,
    val data: List<String>
)