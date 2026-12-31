package com.muawin.namaz

import android.app.Activity
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.pdf.PdfRenderer
import android.os.Bundle
import android.os.ParcelFileDescriptor
import android.view.Gravity
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import java.io.File
import java.io.FileOutputStream

class MainActivity : Activity() {
    private var renderer: PdfRenderer? = null
    private var descriptor: ParcelFileDescriptor? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(242, 239, 232))
        }

        val header = TextView(this).apply {
            text = "मुआविन नमाज़"
            textSize = 22f
            gravity = Gravity.CENTER
            setTextColor(Color.rgb(45, 55, 45))
            setBackgroundColor(Color.WHITE)
            setPadding(16, 18, 16, 18)
        }
        root.addView(header, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
        ))

        val scroll = ScrollView(this)
        val pages = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(8, 10, 8, 10)
        }
        scroll.addView(pages)
        root.addView(scroll, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        ))
        setContentView(root)

        try {
            val pdfFile = File(cacheDir, "Muawin_Namaz_Complete.pdf")
            assets.open("Muawin_Namaz_Complete.pdf").use { input ->
                FileOutputStream(pdfFile).use { output -> input.copyTo(output) }
            }
            descriptor = ParcelFileDescriptor.open(
                pdfFile, ParcelFileDescriptor.MODE_READ_ONLY
            )
            renderer = PdfRenderer(descriptor!!)

            val displayWidth = resources.displayMetrics.widthPixels -
                (16 * resources.displayMetrics.density).toInt()

            for (index in 0 until renderer!!.pageCount) {
                val page = renderer!!.openPage(index)
                val scale = displayWidth.toFloat() / page.width.toFloat()
                val bitmap = Bitmap.createBitmap(
                    displayWidth,
                    (page.height * scale).toInt().coerceAtLeast(1),
                    Bitmap.Config.ARGB_8888
                )
                bitmap.eraseColor(Color.WHITE)
                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                page.close()

                val image = ImageView(this).apply {
                    setImageBitmap(bitmap)
                    adjustViewBounds = true
                    scaleType = ImageView.ScaleType.FIT_CENTER
                    contentDescription = "PDF पृष्ठ ${index + 1}"
                    setBackgroundColor(Color.WHITE)
                }
                pages.addView(image, LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ))

                if (index != renderer!!.pageCount - 1) {
                    val gap = android.view.View(this).apply {
                        setBackgroundColor(Color.rgb(205, 199, 188))
                    }
                    pages.addView(gap, LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        (12 * resources.displayMetrics.density).toInt()
                    ))
                }
            }
        } catch (e: Exception) {
            val error = TextView(this).apply {
                text = "PDF खोलने में समस्या हुई: ${e.localizedMessage ?: "Unknown error"}"
                textSize = 16f
                setPadding(20, 20, 20, 20)
            }
            pages.addView(error)
        }
    }

    override fun onDestroy() {
        renderer?.close()
        descriptor?.close()
        super.onDestroy()
    }
}
