package com.example.ghrce.viewmodel


import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ghrce.repository.FileRepository
import com.example.ghrce.room.FileEntity
import com.example.ghrce.room.FileEntityPractical
import com.example.ghrce.room.ModelEntityPyq
import kotlinx.coroutines.launch
import okhttp3.ResponseBody
import java.io.File

class StudyMaterialViewModel(private val repository: FileRepository) : ViewModel() {


    //file opening part pdf
    suspend fun downloadPdf(context: Context, url: String, fileName: String): File {
        return repository.downloadPdf(context, url, fileName)
    }
//------------------------------
    private val _notes = MutableLiveData<List<String>>()
    private val _practical = MutableLiveData<List<String>>()


    val notes: LiveData<List<String>> = _notes
    val practical: LiveData<List<String>> = _practical



    //---------------------------Notes-------------------------
    fun loadNotes() {
        viewModelScope.launch {
            _notes.value = repository.getNotes()
        }
    }

    private val _files = MutableLiveData<List<FileEntity>>()
    val files: LiveData<List<FileEntity>> = _files

    // pdf show part
    fun loadFiles(subject: String) {
        viewModelScope.launch {
            _files.value = repository.getFilesBySubject(subject)
        }
    }

//    --------------------Practicals ------------------------------
    fun loadPracticals() {
        viewModelScope.launch {
            _practical.value = repository.getPractical()
        }
    }

    private val _practicalFiles = MutableLiveData<List<FileEntityPractical>>()
    val practicalFiles: LiveData<List<FileEntityPractical>> = _practicalFiles

    fun loadPracticalFiles(subject: String) {
        viewModelScope.launch {
            _practicalFiles.value = repository.getFilesByPractical(subject)
        }
    }

//---------------------------PYQ--------------------------

    private val _semesters = MutableLiveData<List<String>>()
    val semesters: LiveData<List<String>> = _semesters

    fun loadSemesters(year: Int) {
        viewModelScope.launch {
            _semesters.value = repository.getSemesters(year)
        }
    }

    private val _pyqFiles = MutableLiveData<List<ModelEntityPyq>>()
    val pyqFiles: LiveData<List<ModelEntityPyq>> = _pyqFiles

    fun loadPyqFiles(year: Int, displayName: String) {
        viewModelScope.launch {
            _pyqFiles.value = repository.getPyqFiles(year, displayName)
        }
    }





}