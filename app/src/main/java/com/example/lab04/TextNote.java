package com.example.lab04;


public class TextNote extends Note {
    private String content;

    public TextNote(String title, String content, String strOfDate) {
        super(title);
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }



    @Override
    public String getSummary() {
        if (content == null || content.isEmpty()) {
            return "ไม่มีเนื้อหา";
        }
        // สรุปเนื้อหาโดยการตัดข้อความไม่เกิน 20 ตัวอักษร
        return content.length() > 20 ? content.substring(0, 20) + "..." : content;
    }
}