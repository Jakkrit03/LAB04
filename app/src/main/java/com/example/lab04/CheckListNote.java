package com.example.lab04;


import java.util.List;

public class CheckListNote extends Note {
    private List<String> checkList;

    public CheckListNote(String title, List<String> checkList) {
        super(title);
        this.checkList = checkList;
    }

    public List<String> getCheckList() {
        return checkList;
    }

    public void setCheckList(List<String> checkList) {
        this.checkList = checkList;
    }

    @Override
    public String getSummary() {
        if (checkList == null || checkList.isEmpty()) {
            return "ไม่มีรายการใน Checklist";
        }
        return "มีทั้งหมด " + checkList.size() + " รายการ (รายการแรก: " + checkList.get(0) + ")";
    }
}