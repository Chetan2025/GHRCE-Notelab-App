package com.example.ghrce.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ghrce.R
import com.github.barteksc.pdfviewer.PDFView
import java.io.File

class PdfViewerActivity : AppCompatActivity() {

    private lateinit var pdfView: PDFView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pdf_viewer)

        pdfView = findViewById(R.id.pdfView)

        val path = intent.getStringExtra("pdfPath") ?: return

        pdfView
            .fromFile(File(path))
            .enableSwipe(true)
            .enableDoubletap(true)
            .spacing(10)
            .load()
    }
}