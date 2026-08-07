package com.example.lab04;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button addButton;
    Button browseButton;
    ImageView logoImage;
    ProgressBar loadData;
    public static User currentUser = new User("A001", "weerapat", "123456");

    private static final String TAG = "Lab04";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
//add button
        addButton = findViewById(R.id.button3);
        browseButton = findViewById(R.id.button2);
        loadData = findViewById(R.id.progressBar);
        loadData.setVisibility(View.GONE);

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("AddNote");
                Intent AddNote = new Intent(getApplicationContext(), AddNoteActivity.class);
                startActivity(AddNote);
            }
        });


        browseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //show progress bar
                loadData.setVisibility(View.VISIBLE);
                //thread
                new Thread(() -> {
                    //load data from db
                    try{
                    Thread.sleep(4000);
                    }catch (InterruptedException e){
                    }
                    runOnUiThread(() -> {
                        loadData.setVisibility(View.GONE);
                        Intent BrowseNote = new Intent(getApplicationContext(), BrowseNoteActivity.class);
                        startActivity(BrowseNote);
                        finish();

                    });

                }).start();


            }
        });
        logoImage = findViewById(R.id.imageView);
        logoImage.setImageResource(R.drawable.giphy);


        }

    }
