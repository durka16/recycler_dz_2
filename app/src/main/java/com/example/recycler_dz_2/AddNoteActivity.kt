package com.example.recycler_dz_2

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AddNoteActivity: AppCompatActivity() {
    private lateinit var editTextNote: EditText
    private lateinit var buttonSaveNote: Button

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.add_note_activity)

        editTextNote = findViewById(R.id.editTextNote)
        buttonSaveNote = findViewById(R.id.buttonSaveNote)

        buttonSaveNote.setOnClickListener{
            val noteText = editTextNote.text.toString()

            if (noteText.isNotEmpty()){
                val resultIntent = Intent()
                resultIntent.putExtra(EXTRA_NOTE, noteText)
                setResult(Activity.RESULT_OK, resultIntent)
                finish()
            }
            else {
                setResult(Activity.RESULT_CANCELED)
                finish()
            }
        }
    }

    companion object{
        const val EXTRA_NOTE = "com.example.recycler_dz_2.EXTRA_NOTE"
    }
}