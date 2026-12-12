package com.example.util

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Bundle
import android.os.CancellationSignal
import android.os.ParcelFileDescriptor
import android.print.PageRange
import android.print.PrintAttributes
import android.print.PrintDocumentAdapter
import android.print.PrintDocumentInfo
import android.print.PrintManager
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.FileProvider
import com.example.model.ChapterContent
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream

object PdfExportHelper {

    fun generateChapterNotesPdf(context: Context, chapter: ChapterContent): Result<File> {
        return try {
            val pdfDir = File(context.cacheDir, "pdfs").apply { mkdirs() }
            val safeName = chapter.id.replace(Regex("[^a-zA-Z0-9_-]"), "_")
            val outputFile = File(pdfDir, "StudySmart_${safeName}.pdf")

            val pageWidth = 595 // A4 width in points
            val pageHeight = 842 // A4 height in points
            val margin = 42f
            val contentWidth = (pageWidth - margin * 2).toInt()

            val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#4C1D95")
                textSize = 18f
                isFakeBoldText = true
            }
            val subHeaderPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#6D28D9")
                textSize = 13f
                isFakeBoldText = true
            }
            val bodyPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#1F2937")
                textSize = 11f
            }
            val metaPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#6B7280")
                textSize = 9.5f
            }

            val document = PdfDocument()
            var pageNumber = 1
            var page = document.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create())
            var canvas = page.canvas
            var y = margin

            fun newPageIfNeeded(requiredHeight: Float) {
                if (y + requiredHeight > pageHeight - margin) {
                    canvas.drawText("STUDY SMART • UP Board कक्षा ${chapter.classNumber} • पृष्ठ $pageNumber", margin, pageHeight - 20f, metaPaint)
                    document.finishPage(page)
                    pageNumber++
                    page = document.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create())
                    canvas = page.canvas
                    y = margin
                }
            }

            fun drawBlock(text: String, paint: TextPaint, extraSpaceAfter: Float = 8f) {
                val layout = StaticLayout.Builder
                    .obtain(text, 0, text.length, paint, contentWidth)
                    .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                    .setLineSpacing(2f, 1.15f)
                    .build()
                newPageIfNeeded(layout.height + extraSpaceAfter)
                canvas.save()
                canvas.translate(margin, y)
                layout.draw(canvas)
                canvas.restore()
                y += layout.height + extraSpaceAfter
            }

            drawBlock("STUDY SMART — हिंदी अध्ययन नोट्स", metaPaint, 4f)
            drawBlock("अध्याय ${chapter.chapterNumber}: ${chapter.titleHi} (${chapter.titleEn})", titlePaint, 4f)
            drawBlock("${chapter.syllabusReference} | ${chapter.verificationStatus.badgeHi}", metaPaint, 12f)

            if (chapter.introduction.isNotBlank()) {
                drawBlock("1. अध्याय परिचय", subHeaderPaint, 4f)
                drawBlock(chapter.introduction, bodyPaint, 10f)
            }
            if (chapter.learningObjectives.isNotEmpty()) {
                drawBlock("2. सीखने के उद्देश्य", subHeaderPaint, 4f)
                chapter.learningObjectives.forEach { drawBlock("• $it", bodyPaint, 4f) }
                y += 6f
            }
            if (chapter.simpleHindiNotes.isNotEmpty()) {
                drawBlock("3. सरल हिंदी नोट्स", subHeaderPaint, 4f)
                chapter.simpleHindiNotes.forEach { drawBlock(it, bodyPaint, 6f) }
                y += 4f
            }
            if (chapter.definitions.isNotEmpty()) {
                drawBlock("4. महत्वपूर्ण परिभाषाएँ", subHeaderPaint, 4f)
                chapter.definitions.forEach { drawBlock("• ${it.term}: ${it.meaningHi}", bodyPaint, 5f) }
                y += 4f
            }
            if (chapter.examples.isNotEmpty()) {
                drawBlock("5. प्रमुख उदाहरण", subHeaderPaint, 4f)
                chapter.examples.forEach { drawBlock(it, bodyPaint, 5f) }
                y += 4f
            }
            if (chapter.shortQuestions.isNotEmpty()) {
                drawBlock("6. लघु उत्तरीय प्रश्न", subHeaderPaint, 4f)
                chapter.shortQuestions.forEachIndexed { idx, q ->
                    drawBlock("प्र.${idx + 1}: ${q.question}\nउत्तर: ${q.answer}", bodyPaint, 6f)
                }
            }
            if (chapter.longQuestions.isNotEmpty()) {
                drawBlock("7. दीर्घ उत्तरीय प्रश्न", subHeaderPaint, 4f)
                chapter.longQuestions.forEachIndexed { idx, q ->
                    drawBlock("प्र.${idx + 1}: ${q.question}\nउत्तर: ${q.answer}", bodyPaint, 6f)
                }
            }
            if (chapter.quickRevisionPoints.isNotEmpty()) {
                drawBlock("8. त्वरित पुनरावृत्ति सारांश", subHeaderPaint, 4f)
                chapter.quickRevisionPoints.forEach { drawBlock("✓ $it", bodyPaint, 4f) }
            }

            canvas.drawText("STUDY SMART • UP Board कक्षा ${chapter.classNumber} • पृष्ठ $pageNumber", margin, pageHeight - 20f, metaPaint)
            document.finishPage(page)

            FileOutputStream(outputFile).use { out ->
                document.writeTo(out)
            }
            document.close()
            Result.success(outputFile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun sharePdfFile(context: Context, pdfFile: File, chapterTitle: String) {
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            pdfFile
        )
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, "STUDY SMART नोट्स: $chapterTitle")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(shareIntent, "PDF नोट्स शेयर या सेव करें"))
    }

    fun printPdfFile(context: Context, pdfFile: File, jobTitle: String) {
        val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager ?: return
        val adapter = object : PrintDocumentAdapter() {
            override fun onLayout(
                oldAttributes: PrintAttributes?,
                newAttributes: PrintAttributes?,
                cancellationSignal: CancellationSignal?,
                callback: LayoutResultCallback?,
                extras: Bundle?
            ) {
                if (cancellationSignal?.isCanceled == true) {
                    callback?.onLayoutCancelled()
                    return
                }
                val info = PrintDocumentInfo.Builder(pdfFile.name)
                    .setContentType(PrintDocumentInfo.CONTENT_TYPE_DOCUMENT)
                    .build()
                callback?.onLayoutFinished(info, true)
            }

            override fun onWrite(
                pages: Array<out PageRange>?,
                destination: ParcelFileDescriptor?,
                cancellationSignal: CancellationSignal?,
                callback: WriteResultCallback?
            ) {
                try {
                    FileInputStream(pdfFile).use { input ->
                        FileOutputStream(destination?.fileDescriptor).use { output ->
                            input.copyTo(output)
                        }
                    }
                    callback?.onWriteFinished(arrayOf(PageRange.ALL_PAGES))
                } catch (e: Exception) {
                    callback?.onWriteFailed(e.message)
                }
            }
        }
        printManager.print(jobTitle, adapter, PrintAttributes.Builder().build())
    }
}
