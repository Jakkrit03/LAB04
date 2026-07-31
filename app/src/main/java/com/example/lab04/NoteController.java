package com.example.lab04;

public class NoteController {
    private AddNoteActivity view;
    public NoteController(AddNoteActivity View) {
        this.view = view;
    }
    public void saveNote(String title, String content,String date){
        TextNote textNote1 = new TextNote(title,date);
        textNote1.setContent(content);

       view.display888(textNote1);
    }

}
