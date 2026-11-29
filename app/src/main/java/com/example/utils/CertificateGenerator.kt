package com.example.utils

import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Typeface
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.core.content.FileProvider
import androidx.core.content.res.ResourcesCompat
import com.example.R
import com.example.data.CertificateRecord
import java.io.File
import java.io.FileOutputStream

/**
 * Generates high-resolution 1600x1200 PNG graduation certificates using the swappable
 * R.drawable.img_certificate_bg template.
 *
 * TEMPLATE SWAP GUIDE:
 * Replace res/drawable/img_certificate_bg.jpg with your official ThinkTuro certificate
 * background image at any time—text coordinates and QR verification block remain cleanly aligned.
 */
object CertificateGenerator {

    fun renderCertificateBitmap(context: Context, cert: CertificateRecord): Bitmap {
        val width = 1600
        val height = 1200
        val result = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(result)

        // 1. Load swappable certificate background template
        val bgRaw = BitmapFactory.decodeResource(context.resources, R.drawable.img_certificate_bg)
        if (bgRaw != null) {
            canvas.drawBitmap(bgRaw, null, Rect(0, 0, width, height), Paint(Paint.ANTI_ALIAS_FLAG))
            bgRaw.recycle()
        } else {
            canvas.drawColor(Color.parseColor("#0F172A"))
        }

        // Soft ivory inner card panel for guaranteed readability regardless of background template
        val panelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(238, 248, 250, 252)
        }
        val panelRect = RectF(150f, 130f, width - 150f, height - 130f)
        canvas.drawRoundRect(panelRect, 36f, 36f, panelPaint)

        val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 5f
            color = Color.parseColor("#1D2A5E")
        }
        canvas.drawRoundRect(panelRect, 36f, 36f, borderPaint)

        val goldAccentPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 2.5f
            color = Color.parseColor("#D97706")
        }
        canvas.drawRoundRect(RectF(168f, 148f, width - 168f, height - 148f), 26f, 26f, goldAccentPaint)

        val displayFont = ResourcesCompat.getFont(context, R.font.space_grotesk) ?: Typeface.DEFAULT_BOLD
        val bodyFont = ResourcesCompat.getFont(context, R.font.plus_jakarta_sans) ?: Typeface.SANS_SERIF
        val monoFont = ResourcesCompat.getFont(context, R.font.jetbrains_mono) ?: Typeface.MONOSPACE

        // Brand Header (Official ThinkTuro Logo Image)
        val logoRaw = BitmapFactory.decodeResource(context.resources, R.drawable.logo_thinkturo)
        if (logoRaw != null) {
            val logoSize = 94f
            val logoLeft = (width - logoSize) / 2f
            val logoTop = 160f
            canvas.drawBitmap(
                logoRaw,
                null,
                RectF(logoLeft, logoTop, logoLeft + logoSize, logoTop + logoSize),
                Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
            )
            logoRaw.recycle()
        }

        // Certificate Title
        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = displayFont
            textSize = 64f
            color = Color.parseColor("#1E3A8A")
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(cert.courseTitle.let { "Certificate of Completion" }, width / 2f, 330f, titlePaint)

        val subPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = bodyFont
            textSize = 28f
            color = Color.parseColor("#475569")
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("THIS RECOGNIZES THAT EXPLORER", width / 2f, 410f, subPaint)

        // Student Name
        val namePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = displayFont
            textSize = 72f
            color = Color.parseColor("#090E23")
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(cert.studentName, width / 2f, 515f, namePaint)

        // Divider line under name
        val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#0284C7")
            strokeWidth = 4f
        }
        canvas.drawLine(width / 2f - 280f, 545f, width / 2f + 280f, 545f, linePaint)

        // Course & Achievement
        val courseLabelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = bodyFont
            textSize = 30f
            color = Color.parseColor("#334155")
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("has successfully completed all seven worlds of the", width / 2f, 615f, courseLabelPaint)

        val courseTitlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = displayFont
            textSize = 42f
            color = Color.parseColor("#0F766E")
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(cert.courseTitle, width / 2f, 680f, courseTitlePaint)

        val achievementPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = displayFont
            textSize = 32f
            color = Color.parseColor("#B45309")
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("Achievement: ${cert.achievementTitle}", width / 2f, 745f, achievementPaint)

        // Footer metadata (left)
        val metaPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = monoFont
            textSize = 22f
            color = Color.parseColor("#334155")
            textAlign = Paint.Align.LEFT
        }
        canvas.drawText("DATE: ${cert.completionDateDisplay}", 220f, 880f, metaPaint)
        canvas.drawText("CERT ID: ${cert.certificateNumber}", 220f, 920f, metaPaint)
        canvas.drawText("VERIFY: ${cert.verificationCode}", 220f, 960f, metaPaint)
        canvas.drawText("FOUNDER: Mr. Saksham Mehra", 220f, 1000f, metaPaint)

        // Deterministic Verification QR-style Matrix (right)
        drawVerificationMatrix(canvas, cert.verificationCode, width - 350f, 835f, 132f)

        // Non-accredited disclaimer
        val disclaimerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = bodyFont
            textSize = 18f
            color = Color.parseColor("#64748B")
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(
            "Educational completion certificate by ThinkTuro • Founder: Mr. Saksham Mehra. Recognizes curriculum mastery; not an accredited degree.",
            width / 2f,
            1042f,
            disclaimerPaint
        )

        return result
    }

    private fun drawVerificationMatrix(canvas: Canvas, code: String, left: Float, top: Float, size: Float) {
        val grid = 11
        val cell = size / grid
        val bg = Paint().apply { color = Color.WHITE }
        canvas.drawRect(left - 8f, top - 8f, left + size + 8f, top + size + 8f, bg)
        val dark = Paint().apply { color = Color.parseColor("#090E23") }
        val hashSeed = code.hashCode()
        for (r in 0 until grid) {
            for (c in 0 until grid) {
                val isFinder = (r < 3 && c < 3) || (r < 3 && c >= grid - 3) || (r >= grid - 3 && c < 3)
                val bit = ((hashSeed ushr ((r * grid + c) % 31)) xor (r * 7 + c * 13)) and 1
                if (isFinder || bit == 1) {
                    canvas.drawRect(
                        left + c * cell,
                        top + r * cell,
                        left + (c + 1) * cell - 1f,
                        top + (r + 1) * cell - 1f,
                        dark
                    )
                }
            }
        }
    }

    fun generateAndCachePng(context: Context, cert: CertificateRecord): File {
        val dir = File(context.cacheDir, "certificates").apply { mkdirs() }
        val file = File(dir, "ThinkTuro_${cert.certificateNumber}.png")
        val bmp = renderCertificateBitmap(context, cert)
        FileOutputStream(file).use { out ->
            bmp.compress(Bitmap.CompressFormat.PNG, 100, out)
        }
        bmp.recycle()
        return file
    }

    fun saveToDevicePictures(context: Context, cert: CertificateRecord): Result<String> {
        return try {
            val bmp = renderCertificateBitmap(context, cert)
            val fileName = "ThinkTuro_Certificate_${cert.certificateNumber}.png"
            val values = ContentValues().apply {
                put(MediaStore.Images.Media.DISPLAY_NAME, fileName)
                put(MediaStore.Images.Media.MIME_TYPE, "image/png")
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    put(MediaStore.Images.Media.RELATIVE_PATH, "${Environment.DIRECTORY_PICTURES}/ThinkTuro")
                    put(MediaStore.Images.Media.IS_PENDING, 1)
                }
            }
            val resolver = context.contentResolver
            val uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
                ?: throw IllegalStateException("Could not create MediaStore entry.")
            resolver.openOutputStream(uri)?.use { out ->
                bmp.compress(Bitmap.CompressFormat.PNG, 100, out)
            }
            bmp.recycle()
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                values.clear()
                values.put(MediaStore.Images.Media.IS_PENDING, 0)
                resolver.update(uri, values, null, null)
            }
            Result.success("Saved to Pictures/ThinkTuro/$fileName")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun createShareIntent(context: Context, cert: CertificateRecord): Intent {
        val file = generateAndCachePng(context, cert)
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        return Intent(Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(
                Intent.EXTRA_TEXT,
                "I completed the Artificial Intelligence Learning Adventure on ThinkTuro! Certificate ID: ${cert.certificateNumber}"
            )
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
    }
}
