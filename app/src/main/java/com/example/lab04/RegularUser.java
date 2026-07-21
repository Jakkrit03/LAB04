package com.example.lab04;

public class RegularUser extends User {
    private int noteLimit;

    public RegularUser(String id, String name, String password, int noteLimit) {
        super(id, name, password);
        this.noteLimit = noteLimit;
    }

    public int getNoteLimit() {
        return noteLimit;
    }

    public void setNoteLimit(int noteLimit) {
        this.noteLimit = noteLimit;
    }
}
