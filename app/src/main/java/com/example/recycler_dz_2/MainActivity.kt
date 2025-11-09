package com.example.recycler_dz_2

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var buttonAddNote: Button
    private lateinit var buttonSave: Button
    private lateinit var buttonLoad: Button
    private lateinit var recyclerViewNotes: RecyclerView

    // Initialize the list and adapter here
    private val notesList = ArrayList<String>()
    private val noteAdapter = NotesAdapter(notesList)

    private lateinit var fileHandler: FileHandler

    private val saveFileLauncher = registerForActivityResult(ActivityResultContracts.CreateDocument("text/plain")) { uri: Uri? ->
        uri?.let {
            fileHandler.saveNotesToUri(it, notesList)
            // Clear the list and update the adapter after saving
            notesList.clear()
            noteAdapter.notifyDataSetChanged()
        }
    }

    private val openFileLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            val loadedNotes = fileHandler.loadNotesFromUri(it)
            notesList.clear()
            notesList.addAll(loadedNotes)
            noteAdapter.notifyDataSetChanged()
        }
    }

    private val addNoteLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val newNoteText = result.data?.getStringExtra(AddNoteActivity.EXTRA_NOTE)
            if (!newNoteText.isNullOrEmpty()) {
                notesList.add(newNoteText)
                noteAdapter.notifyItemInserted(notesList.size - 1)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_activity)

        fileHandler = FileHandler(this)

        buttonAddNote = findViewById(R.id.buttonAddNote)
        buttonSave = findViewById(R.id.buttonSave)
        buttonLoad = findViewById(R.id.buttonLoad)
        recyclerViewNotes = findViewById(R.id.recyclerViewNotes)

        setupRecyclerView()

        buttonAddNote.setOnClickListener {
            val intent = Intent(this, AddNoteActivity::class.java)
            addNoteLauncher.launch(intent)
        }

        buttonSave.setOnClickListener {
            saveFileLauncher.launch("notes.txt")
        }

        buttonLoad.setOnClickListener {
            openFileLauncher.launch("text/plain")
        }
    }

    private fun setupRecyclerView() {
        recyclerViewNotes.adapter = noteAdapter
        recyclerViewNotes.layoutManager = LinearLayoutManager(this)
    }
}