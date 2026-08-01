package com.example.ghrce.repository

import android.content.Context
import com.example.ghrce.room.quary.NotesDao
import com.example.ghrce.room.FileEntity
import com.example.ghrce.room.FileEntityPractical
import com.example.ghrce.room.ModelEntityPyq
import com.example.ghrce.room.quary.PracticalDao
import com.example.ghrce.room.quary.PyqDao
import com.example.ghrce.utils.PdfDownloader
import com.example.ghrce.utils.VersionManager
import com.example.ghrce.utils.api.ApiService
import java.io.File

class FileRepository(
    private val api: ApiService,
    private val Notesdao: NotesDao,
    private val practicalDao: PracticalDao,
    private val pyqDao: PyqDao
) {

    //    this is for the subject file/pdf



    //    this is for the downloading and opening the file pdf
    suspend fun downloadPdf(context: Context, url: String, fileName: String): File {
        // Cache check
        val pdfFile = PdfDownloader.getPdfFile(context, fileName)
        if (pdfFile.exists()) {
            return pdfFile
        }
        // Download
        val body = api.downloadPdf(url)
        // Save and return
        return PdfDownloader.savePdf(context, body, fileName)
    }
//-------------------------------NOTEs

    suspend fun getNotes(): List<String> {


        var files = Notesdao.getAllFiles() // room se data nikal rha hai

        if (files.isEmpty()) {
            val response = api.getNotes()  // api call get data form backend

            val entityList = response.subjects.map {

                FileEntity(
                    id = it.id,
                    subject = it.subject,
                    title = it.title,
                    name = it.name,
                    fileId = it.fileId,
                    downloadUrl = it.downloadUrl,
                    viewUrl = it.viewUrl,
                    lastModified = it.lastModified
                )
            }

            Notesdao.insertFiles(entityList)

            files = Notesdao.getAllFiles()
        }

        return files
    }
    suspend fun getFilesBySubject(subject: String): List<FileEntity> {
        return Notesdao.getFilesBySubject(subject)
    }


    //----------------------------Practical------------------
    suspend fun getPractical(): List<String> {

        var practical = practicalDao.getAllPractical()

        if (practical.isEmpty()) {

            val response = api.getPractical()

            val entityList = response.subjects.map {

                FileEntityPractical(
                    id = it.id,
                    subject = it.subject,
                    title = it.title,
                    name = it.name,
                    fileId = it.fileId,
                    downloadUrl = it.downloadUrl,
                    viewUrl = it.viewUrl,
                    lastModified = it.lastModified
                )
            }

            practicalDao.insertPractical(entityList)

            practical = practicalDao.getAllPractical()
        }

        return practical
    }

    suspend fun getFilesByPractical(subject: String): List<FileEntityPractical> {
        return practicalDao.getFilesByPractical(subject)
    }


    //----------------------------PYQ
    suspend fun getSemesters(year: Int): List<String> {

        var semesters = pyqDao.getSemesters(year)

        if (semesters.isEmpty()) {

            val response = api.getPyq()
//
            val entityList = response.pyq.map {

                ModelEntityPyq(
                    id = it.id,
                    display_name = it.display_name,
                    paper_name = it.paper_name,
                    url = it.url,
                    study_year = it.study_year
                )

            }


            pyqDao.insertPyq(entityList)

            semesters = pyqDao.getSemesters(year)
        }

        return semesters
    }

    suspend fun getPyqFiles(year: Int, displayName: String): List<ModelEntityPyq> {
        return pyqDao.getFiles(year, displayName)
    }

}