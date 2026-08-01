package com.example.ghrce.activity.pyq

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.ghrce.R
import com.example.ghrce.activity.pyq.PyqSemesterActivity

class PyqYearActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pyq_year)

        findViewById<Button>(R.id.btnFirst).setOnClickListener {
            openSemester(1)
        }

        findViewById<Button>(R.id.btnSecond).setOnClickListener {
            openSemester(2)
        }

        findViewById<Button>(R.id.btnThird).setOnClickListener {
            openSemester(3)
        }

        findViewById<Button>(R.id.btnFourth).setOnClickListener {
            openSemester(4)
        }
    }

    private fun openSemester(year: Int) {
        val intent = Intent(this, PyqSemesterActivity::class.java)
        intent.putExtra("year", year)
        startActivity(intent)
    }
}