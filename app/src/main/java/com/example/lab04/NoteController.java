package com.example.lab04;

import java.util.Date;

public class NoteController {

    private AddNoteActivity view;

    public NoteController(AddNoteActivity view) {
        this.view = view;
    }

    public void saveNote(String strOftitle, String strOfContent, String strOfDate) {
        Note newNote;
        newNote = new TextNote(strOftitle, strOfContent, strOfDate);
//        TextNote textNote1 = new TextNote(strOftitle, strOfContent);
//         view.display888(textNote1);
    }

}
