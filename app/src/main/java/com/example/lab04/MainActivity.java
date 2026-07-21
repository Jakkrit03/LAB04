package com.example.lab04;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "Lab04Debug";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ===================================================
        // 1. ทดสอบ RegularUser (เรียกใช้ทุก Getters & Setters)
        // ===================================================
        RegularUser user = new RegularUser("USR-067", "Weerapat", "password6812247053", 10);

        // 호출 Getters
        Log.d(TAG, "--- USER ORIGINAL DATA ---");
        Log.d(TAG, "User ID: " + user.getId());
        Log.d(TAG, "User Name: " + user.getName());
        Log.d(TAG, "Password: " + user.getPassword());
        Log.d(TAG, "Note Limit: " + user.getNoteLimit());

        // 호출 Setters (แก้ปัญหา 'Method is never used')
        user.setName("Weerapat ");
        user.setPassword("newPass5678");
        user.setNoteLimit(12);

        Log.d(TAG, "--- USER UPDATED DATA ---");
        Log.d(TAG, "Updated Name: " + user.getName());
        Log.d(TAG, "Updated Password: " + user.getPassword());
        Log.d(TAG, "Updated Note Limit: " + user.getNoteLimit());


        // ===================================================
        // 2. ทดสอบ TextNote (เรียกใช้ทุก Getters, Setters & Methods)
        // ===================================================
        TextNote textNote = new TextNote("โน้ตเดิม", "ข้อความเดิม");

        // Getters & Abstract Methods
        Log.d(TAG, "--- TEXT NOTE ORIGINAL ---");
        Log.d(TAG, "Title: " + textNote.getTitle());
        Log.d(TAG, "Content: " + textNote.getContent());
        Log.d(TAG, "Created Date: " + textNote.getCreatedDate());
        Log.d(TAG, "Summary: " + textNote.getSummary());

        //  Setters (เพื่อเคลียร์ setTitle & setContent warning)
        textNote.setTitle("เป้าหมายใหม่ ยกเวท");
        textNote.setContent("Leg Press >= 200 kg");

        Log.d(TAG, "--- TEXT NOTE UPDATED ---");
        Log.d(TAG, "New Title: " + textNote.getTitle());
        Log.d(TAG, "New Content: " + textNote.getContent());
        Log.d(TAG, "New Summary: " + textNote.getSummary());


        // ===================================================
        // 3. ทดสอบ CheckListNote (เรียกใช้ทุก Getters, Setters & Methods)
        // ===================================================
        CheckListNote checkListNote = new CheckListNote("รายการเดิม", new ArrayList<>());

        // 호출 Getters & Abstract Methods
        Log.d(TAG, "--- CHECKLIST NOTE ORIGINAL ---");
        Log.d(TAG, "Title: " + checkListNote.getTitle());
        Log.d(TAG, "Checklist: " + checkListNote.getCheckList());
        Log.d(TAG, "Summary: " + checkListNote.getSummary());

        // 호출 Setters (เพื่อเคลียร์ setTitle & setCheckList warning)
        checkListNote.setTitle("ของต้องซื้อเข้าบ้าน");
        List<String> items = Arrays.asList("นมสด", "ไข่ไก่ 1 แผง", "กาแฟ", "ขนมปัง");
        checkListNote.setCheckList(items);

        Log.d(TAG, "--- CHECKLIST NOTE UPDATED ---");
        Log.d(TAG, "New Title: " + checkListNote.getTitle());
        Log.d(TAG, "New Checklist: " + checkListNote.getCheckList());
        Log.d(TAG, "New Summary: " + checkListNote.getSummary());
    }
}