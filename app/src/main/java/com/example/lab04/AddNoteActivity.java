package com.example.lab04;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Date;

public class AddNoteActivity extends AppCompatActivity {
    EditText title,content;
    Button addNote;
    TextView showNote;
    NoteController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        title = findViewById(R.id.editTextText);
        content = findViewById(R.id.editTextText2);
        addNote = findViewById(R.id.button4);
//        showNote = findViewById(R.id.textView2);
        controller = new NoteController(this);

        addNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                Intent stroftitle = new Intent(getApplicationContext(), MainActivity.class);
                //7/31

                String strOfTitle = title.getText().toString();
                String strOfContent = content.getText().toString();
                String strOfDate = new Date().toString();

                controller.saveNote(strOfTitle, strOfContent, strOfDate);

            }

        });

    }
    void display888(TextNote note) {
        showNote.setText(note.getSummary());
    }
}