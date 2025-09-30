package me.anisjamadar.imageloadingissues

import android.app.Application
import android.graphics.Bitmap

class MainApplication : Application() {

    private val bitmapPool = mutableListOf<Bitmap>()

    fun addToBitmapPool(bitmap: Bitmap) {
        bitmapPool.add(bitmap)
    }

    fun getBitmapFromPool(height: Int, width: Int): Bitmap? {
        //code for checking size of bitmap

        if (bitmapPool.size > 0) {
            return bitmapPool.removeAt(0)
        }

        return null
    }

}