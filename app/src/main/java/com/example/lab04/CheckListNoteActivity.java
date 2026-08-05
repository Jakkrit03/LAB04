package com.example.lab04;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CheckListNoteActivity extends AppCompatActivity {

    private EditText editTextItem;
    private Button buttonAdd;
    private LinearLayout layoutContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_check_list);


        editTextItem = findViewById(R.id.editTextItem);
        buttonAdd = findViewById(R.id.buttonAdd);
        layoutContainer = findViewById(R.id.layoutContainer);

        // 3. กำหนดว่าถ้ากดปุ่ม "เพิ่ม" ให้ทำงานในเมธอด addItem()
        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addItem();
            }
        });
    }

    //สร้างรายการ CheckBox ใหม่
    private void addItem() {
        // ดึงข้อความจากช่องพิมพ์ และตัดช่องว่างหน้า-หลังออก
        String text = editTextItem.getText().toString().trim();

        // ตรวจสอบว่าถ้าไม่ได้พิมพ์อะไรมา ให้ขึ้นแจ้งเตือนและหยุดทำรายการ
        if (text.isEmpty()) {
            Toast.makeText(this, "กรอกรายการก่อนครัช", Toast.LENGTH_SHORT).show();
            return;
        }

        // สร้างปุ่ม CheckBox ขึ้นมาใหม่ผ่านโค้ด Java
        CheckBox checkBox = new CheckBox(this);
        checkBox.setText(text);     // กำหนดข้อความให้ CheckBox
        checkBox.setTextSize(18);   // กำหนดขนาดตัวอักษร

        // นำ CheckBox ที่สร้างเสร็จแล้วไปต่อท้ายใน LinearLayout
        layoutContainer.addView(checkBox);

        // ลบข้อความในช่องพิมพ์ออก เพื่อให้พิมพ์รายการต่อไปได้ทันที
        editTextItem.setText("");
    }
}