package com.example.ghrce.activity.practical

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ghrce.R
import com.example.ghrce.activity.PdfViewerActivity
import com.example.ghrce.adapter.PracticalAdapter
import com.example.ghrce.repository.FileRepository
import com.example.ghrce.utils.DatabaseProvider
import com.example.ghrce.utils.LoadingDialog
import com.example.ghrce.utils.api.RetrofitClient
import com.example.ghrce.viewmodel.StudyMaterialViewModel
import com.example.ghrce.viewmodel.StudyMaterialViewModelFactory
import kotlinx.coroutines.launch

class LoadPracticalsActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var loadingDialog: LoadingDialog

    private val viewModel: StudyMaterialViewModel by viewModels {
        StudyMaterialViewModelFactory(
            FileRepository(
                RetrofitClient.instance,
                DatabaseProvider.getDatabase(this).fileDao(),
                DatabaseProvider.getDatabase(this).practicalDao(),
                DatabaseProvider.getDatabase(this).pyqDao()
            )
        )
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_file)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        loadingDialog = LoadingDialog(this)

        val subject = intent.getStringExtra("subject") ?: ""

        viewModel.practicalFiles.observe(this) { list ->

            recyclerView.adapter = PracticalAdapter(list) { file ->

                loadingDialog.show()

                lifecycleScope.launch {
                    try {

                        val pdfFile = viewModel.downloadPdf(
                            this@LoadPracticalsActivity,
                            file.downloadUrl,
                            "${file.fileId}.pdf"
                        )

                        loadingDialog.dismiss()

                        val intent = Intent(
                            this@LoadPracticalsActivity,
                            PdfViewerActivity::class.java
                        )

                        intent.putExtra("pdfPath", pdfFile.absolutePath)

                        startActivity(intent)

                    } catch (e: Exception) {

                        loadingDialog.dismiss()

                        Toast.makeText(
                            this@LoadPracticalsActivity,
                            "Download Failed",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        }

        viewModel.loadPracticalFiles(subject)
    }
}