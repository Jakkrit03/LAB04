package com.example.lab04;

import java.util.List;

public class NoteController {
    private AddNoteActivity view;

    public NoteController(AddNoteActivity view) {
        this.view = view;
    }

    // สำหรับจัดการ TextNote
    public void saveNote(String strOfTitle, String strOfContent) {
        // สร้าง Model
        TextNote textNote = new TextNote(strOfTitle, strOfContent);

        // สั่งให้ View แสดงผลโดยส่ง Model กลับไป
        view.displayNote(textNote);
    }

    // สำหรับจัดการ CheckListNote (เพิ่มเติมเพื่อรองรับ Model อีกตัว)
    public void saveCheckListNote(String strOfTitle, List<String> items) {
        // สร้าง Model
        CheckListNote checkListNote = new CheckListNote(strOfTitle, items);

        // สั่งให้ View แสดงผล
        view.displayNote(checkListNote);
    }
}