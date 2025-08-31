package com.example.notes2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddMainActivity extends AppCompatActivity {

    private EditText ed_title, ed_type, ed_content, ed_date;
    private Button bt_save;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_main);

        ed_title = findViewById(R.id.ed_title);
        ed_type = findViewById(R.id.ed_type);
        ed_content = findViewById(R.id.ed_content);
        ed_date = findViewById(R.id.ed_date);
        bt_save = findViewById(R.id.bt_save);

        bt_save.setOnClickListener(v -> saveItem());
    }

    public void saveItem(){

        String title = ed_title.getText().toString();
        String type = ed_type.getText().toString();
        String content = ed_content.getText().toString();
        String date = ed_date.getText().toString();

        Intent intent = new Intent();

        intent.putExtra("title", title);
        intent.putExtra("type", type);
        intent.putExtra("content", content);
        intent.putExtra("date", date);

        setResult(Activity.RESULT_OK, intent);
        finish();
    }
}