package com.example.lab04;



import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button mButton;
    Button addButton;

    private static final String TAG = "Lab04Debug";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //event source
        mButton = findViewById(R.id.button);
        addButton = findViewById(R.id.button3);
        //event Listener , and set event listener to event source
        mButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("Clickkkkkkkkkkk");
                Intent AboutMe = new Intent(getApplicationContext(), AboutMeActivity.class);
                startActivity(AboutMe);

            }
        });
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("AddNote");
                Intent AddNote = new Intent(getApplicationContext(), AddNoteActivity.class);
                startActivity(AddNote);
            }

        });
    }
}