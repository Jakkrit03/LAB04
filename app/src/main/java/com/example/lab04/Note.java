package com.example.lab04;

import java.util.Date;

public abstract class Note {
    private String title;
    private  final Date createdDate;

    // Constructor
    public Note(String title) {
        this.title = title;
        this.createdDate = new Date(); // กำหนดเวลาปัจจุบันอัตโนมัติ
    }

    // Getters & Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    // Abstract method: บังคับให้ class ลูกต้อง implement วิธีการแสดง summary ของตัวเอง
    public abstract String getSummary();
}