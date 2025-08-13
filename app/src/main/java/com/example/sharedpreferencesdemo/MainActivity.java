package com.example.sharedpreferencesdemo;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    EditText editTextNote;
    Button btnAddNote;
    RecyclerView recyclerView;
    NoteAdapter adapter;
    List<Note> notesList;

    SharedPreferences sharedPreferences;
    private static final String PREF_NAME = "notes_pref";
    private static final String KEY_NOTES = "notes_key";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNote = findViewById(R.id.editTextNote);
        btnAddNote = findViewById(R.id.btnAddNote);
        recyclerView = findViewById(R.id.recyclerView);

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        notesList = loadNotes();

        adapter = new NoteAdapter(this, notesList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnAddNote.setOnClickListener(v -> {
            String noteText = editTextNote.getText().toString().trim();
            if (!noteText.isEmpty()) {
                notesList.add(new Note(noteText));
                adapter.notifyItemInserted(notesList.size() - 1);
                saveNotes();
                editTextNote.setText("");
            }
        });
    }

    private void saveNotes() {
        Set<String> noteStrings = new HashSet<>();
        for (Note note : notesList) {
            noteStrings.add(note.getNoteText());
        }
        sharedPreferences.edit().putStringSet(KEY_NOTES, noteStrings).apply();
    }

    private List<Note> loadNotes() {
        Set<String> noteStrings = sharedPreferences.getStringSet(KEY_NOTES, new HashSet<>());
        List<Note> noteObjects = new ArrayList<>();
        for (String text : noteStrings) {
            noteObjects.add(new Note(text));
        }
        return noteObjects;
    }
}