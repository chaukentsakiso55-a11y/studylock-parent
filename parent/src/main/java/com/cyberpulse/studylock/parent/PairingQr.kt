package com.cyberpulse.studylock.parent

import android.graphics.Bitmap
import android.graphics.Color
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter

/** Draws the pairing QR (studylock://pair?code=123456) that the Student app scans. */
object PairingQr {
    fun payload(code: String): String = "studylock://pair?code=$code"

    fun render(code: String, size: Int = 480): Bitmap? = runCatching {
        val matrix = QRCodeWriter().encode(
            payload(code),
            BarcodeFormat.QR_CODE,
            size,
            size,
            mapOf(EncodeHintType.MARGIN to 2)
        )
        val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        for (x in 0 until size) {
            for (y in 0 until size) {
                bitmap.setPixel(x, y, if (matrix.get(x, y)) Color.BLACK else Color.WHITE)
            }
        }
        bitmap
    }.getOrNull()
}
