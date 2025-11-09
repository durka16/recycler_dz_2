package com.example.recycler_dz_2

import android.content.Context
import android.net.Uri
import android.widget.Toast
import java.io.BufferedReader
import java.io.FileOutputStream
import java.io.InputStreamReader


class FileHandler(private val context: Context){
    fun saveNotesToUri(uri: Uri, noteList: List<String>){
        try{
            context.contentResolver.openFileDescriptor(uri, "w")?.use { parcelFileDescriptor ->
                FileOutputStream(parcelFileDescriptor.fileDescriptor).use { fileOutputStream ->
                    val content = noteList.joinToString("\n")
                    fileOutputStream.write(content.toByteArray())
                }
            }
            Toast.makeText(context, "Заметка сохранена!", Toast.LENGTH_SHORT).show()
        }
        catch(e: Exception){
            e.printStackTrace()
            Toast.makeText(context, "Ошибка сохранения!", Toast.LENGTH_SHORT).show()
        }
    }

    fun loadNotesFromUri(uri: Uri): List<String>{
        val loadedNotes = mutableListOf<String>()
        try{
            context.contentResolver.openInputStream(uri)?.use { inputStream ->
                BufferedReader(InputStreamReader(inputStream)).use{ reader ->
                    loadedNotes.addAll(reader.readLines())
                }
            }
            Toast.makeText(context, "Заметка загружена!", Toast.LENGTH_SHORT).show()
        }
        catch(e:Exception){
            e.printStackTrace()
            Toast.makeText(context, "Ошибка при загрузке заметки!", Toast.LENGTH_SHORT).show()
        }
        return loadedNotes.filter{ it.isNotEmpty()}
    }
}