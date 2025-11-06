package com.faid.post5_339

import android.net.Uri

data class Feed(
    val profileImageResId: Int,
    val username: String,
    val caption: String,
    val imageResId: Int? = null,
    val imageUri: Uri? = null
)
