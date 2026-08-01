package com.example.ghrce.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ghrce.R
import com.example.ghrce.room.ModelEntityPyq

class PyqFileAdapter(

    private val list: List<ModelEntityPyq>,
    private val onClick: (ModelEntityPyq) -> Unit

) : RecyclerView.Adapter<PyqFileAdapter.FileViewHolder>() {

    class FileViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val tvFileName: TextView = itemView.findViewById(R.id.tvFileName)
        val btnDownload: Button = itemView.findViewById(R.id.btnDownload)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FileViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pdf_files, parent, false)

        return FileViewHolder(view)
    }

    override fun onBindViewHolder(holder: FileViewHolder, position: Int) {

        val file = list[position]

        holder.tvFileName.text = file.paper_name

        holder.itemView.setOnClickListener {
            onClick(file)
        }

        holder.btnDownload.setOnClickListener {

            // Future download button

        }
    }

    override fun getItemCount(): Int = list.size
}