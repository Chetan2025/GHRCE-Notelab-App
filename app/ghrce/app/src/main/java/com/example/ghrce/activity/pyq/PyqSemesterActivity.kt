package com.example.ghrce.activity.pyq

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ghrce.R
import com.example.ghrce.adapter.SubjectAdapter
import com.example.ghrce.repository.FileRepository
import com.example.ghrce.utils.DatabaseProvider
import com.example.ghrce.utils.api.RetrofitClient
import com.example.ghrce.viewmodel.StudyMaterialViewModel
import com.example.ghrce.viewmodel.StudyMaterialViewModelFactory

class PyqSemesterActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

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
        setContentView(R.layout.activity_notes) // same layout reuse

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Year receive
        val year = intent.getIntExtra("year", 1)

        viewModel.semesters.observe(this) { semesters ->

            recyclerView.adapter = SubjectAdapter(semesters) { semester ->

                val intent = Intent(this, LoadPyqFileActivity::class.java)
                intent.putExtra("year", year)
                intent.putExtra("display_name", semester)
                startActivity(intent)
            }
        }

        viewModel.loadSemesters(year)
    }
}