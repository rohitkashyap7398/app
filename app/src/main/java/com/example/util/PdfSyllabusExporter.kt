package com.example.util

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import androidx.core.content.FileProvider
import com.example.data.Course
import java.io.File
import java.io.FileOutputStream

object PdfSyllabusExporter {
    fun exportAndShareSyllabus(context: Context, course: Course): Result<Unit> = runCatching {
        val pdfDir = File(context.cacheDir, "pdfs").apply { mkdirs() }
        val safeName = course.codeName.lowercase().replace(Regex("[^a-z0-9]+"), "_")
        val file = File(pdfDir, "thecodespark_${safeName}_syllabus.pdf")

        val document = PdfDocument()
        val pageWidth = 595
        val pageHeight = 842
        val margin = 40f
        var pageNum = 1

        var page = document.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create())
        var canvas = page.canvas
        var y = 52f

        val brandPaint = Paint().apply {
            color = Color.rgb(225, 6, 0)
            textSize = 18f
            isFakeBoldText = true
        }
        val titlePaint = Paint().apply {
            color = Color.rgb(17, 18, 24)
            textSize = 16f
            isFakeBoldText = true
        }
        val subtitlePaint = Paint().apply {
            color = Color.rgb(80, 84, 100)
            textSize = 11f
        }
        val sectionPaint = Paint().apply {
            color = Color.rgb(255, 87, 34)
            textSize = 12f
            isFakeBoldText = true
        }
        val bodyPaint = Paint().apply {
            color = Color.rgb(32, 34, 42)
            textSize = 10f
        }

        fun ensureSpace(needed: Float) {
            if (y + needed > pageHeight - 48f) {
                document.finishPage(page)
                pageNum++
                page = document.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create())
                canvas = page.canvas
                y = 48f
            }
        }

        fun drawWrapped(text: String, paint: Paint, indent: Float = 0f, lineHeight: Float = 15f) {
            val maxWidth = pageWidth - margin * 2 - indent
            val words = text.split(" ")
            var line = StringBuilder()
            for (word in words) {
                val test = if (line.isEmpty()) word else "${line} $word"
                if (paint.measureText(test) > maxWidth && line.isNotEmpty()) {
                    ensureSpace(lineHeight)
                    canvas.drawText(line.toString(), margin + indent, y, paint)
                    y += lineHeight
                    line = StringBuilder(word)
                } else {
                    line = StringBuilder(test)
                }
            }
            if (line.isNotEmpty()) {
                ensureSpace(lineHeight)
                canvas.drawText(line.toString(), margin + indent, y, paint)
                y += lineHeight
            }
        }

        canvas.drawText("TheCodeSpark Technologies Private Limited", margin, y, brandPaint)
        y += 22f
        drawWrapped("${course.codeName} — ${course.title}", titlePaint, lineHeight = 20f)
        y += 4f
        drawWrapped("Duration: ${course.duration}  |  Effort: ${course.hours}  |  Modules: ${course.modulesCount}", subtitlePaint)
        drawWrapped("Helpline: +91 7398839769 / +91 9548248925  |  Campus: Indrapuri / Gomti Nagar, Lucknow", subtitlePaint)
        y += 14f

        course.modules.forEach { mod ->
            ensureSpace(44f)
            drawWrapped("${mod.name}: ${mod.title}", sectionPaint, lineHeight = 16f)
            drawWrapped(mod.desc, subtitlePaint, indent = 8f, lineHeight = 14f)
            mod.topics.forEach { topic ->
                drawWrapped("• $topic", bodyPaint, indent = 14f, lineHeight = 14f)
            }
            y += 10f
        }

        document.finishPage(page)
        FileOutputStream(file).use { out -> document.writeTo(out) }
        document.close()

        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, "${course.codeName} Official Syllabus - TheCodeSpark")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        val chooser = Intent.createChooser(shareIntent, "Share or Save Syllabus PDF").apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(chooser)
    }
}
