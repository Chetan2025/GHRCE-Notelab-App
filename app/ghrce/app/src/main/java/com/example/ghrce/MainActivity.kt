package com.example.ghrce

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.ghrce.activity.DownloadActivity
import com.example.ghrce.activity.notes.NotesActivity
import com.example.ghrce.activity.practical.PracticalActivity
import com.example.ghrce.activity.pyq.PyqYearActivity
import com.example.ghrce.utils.VersionManager
import com.example.ghrce.utils.api.RetrofitClient
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        lifecycleScope.launch {
            try {
                val version = RetrofitClient.instance.getVersion()
                VersionManager.save(this@MainActivity, version)
            } catch (e: Exception) {
                e.printStackTrace()
                // Show toast instead of crash
                Toast.makeText(this@MainActivity, "Server is off, please try later", Toast.LENGTH_SHORT).show()
            }
        }

        val notesbtn = findViewById<Button>(R.id.notesbtn)
        val practical = findViewById<Button>(R.id.prabtn)
        val pyq = findViewById<Button>(R.id.pyqbtn)
        val donloadbtn = findViewById<Button>(R.id.downloadbtn)

        notesbtn.setOnClickListener {
            val intent = Intent(this@MainActivity, NotesActivity::class.java)
            startActivity(intent)
        }

        practical.setOnClickListener {
            val intent = Intent(this@MainActivity, PracticalActivity::class.java)
            startActivity(intent)
        }

        pyq.setOnClickListener {
            val intent = Intent(this@MainActivity, PyqYearActivity::class.java)
            startActivity(intent)
        }

        donloadbtn.setOnClickListener {
            val intent = Intent(this@MainActivity, DownloadActivity::class.java)
            startActivity(intent)
        }




    }
}