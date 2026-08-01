package com.example.ghrce.activity.notes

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
import com.example.ghrce.adapter.FilesAdapter
import com.example.ghrce.repository.FileRepository
import com.example.ghrce.utils.DatabaseProvider
import com.example.ghrce.utils.LoadingDialog
import com.example.ghrce.utils.api.RetrofitClient
import com.example.ghrce.viewmodel.StudyMaterialViewModel
import com.example.ghrce.viewmodel.StudyMaterialViewModelFactory
import kotlinx.coroutines.launch

class LoadNotesActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var loadingDialog: LoadingDialog // loading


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


        val subject = intent.getStringExtra("subject") ?: "" // recived the data form the subject name from notes activity
        loadingDialog = LoadingDialog(this)

        // adapter se connect ker rha
        viewModel.files.observe(this) { list ->
            recyclerView.adapter = FilesAdapter(list) { file ->
                loadingDialog.show()
                lifecycleScope.launch {
                    try {
                        val pdfFile = viewModel.downloadPdf(
                            this@LoadNotesActivity,
                            file.downloadUrl,
                            "${file.fileId}.pdf"
                        )

                        loadingDialog.dismiss()

                        val intent = Intent(this@LoadNotesActivity, PdfViewerActivity::class.java)

                        intent.putExtra("pdfPath", pdfFile.absolutePath)

                        startActivity(intent)

                    } catch (e: Exception) {
                        loadingDialog.dismiss()
                        Toast.makeText(
                            this@LoadNotesActivity,
                            "Download Failed",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                }

            }

        }


        viewModel.loadFiles(subject)



    }
}