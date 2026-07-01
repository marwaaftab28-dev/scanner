package com.example.scanner.domain.repository

import android.graphics.Bitmap

interface QrEncoder {
    fun encode(content: String, width: Int = 512, height: Int = 512): Bitmap?
}
