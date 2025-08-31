package com.example.notes2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ChangeActivityMain extends AppCompatActivity {

    private TextView tvTitleChange, tvTypeChange, tvContentChange, tvDateChange;
    private EditText etTitleChange, etTypeChange, etContentChange, etDateChange;
    private Button btSaveChange;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_main);

        tvTitleChange = findViewById(R.id.id_tvTitle_ChangeItem);
        tvTypeChange = findViewById(R.id.id_tvType_ChangeItem);
        tvContentChange = findViewById(R.id.id_tvContent_ChangeItem);
        tvDateChange = findViewById(R.id.id_tvDate_ChangeItem);
        etTitleChange = findViewById(R.id.id_etTitle_ChangeItem);
        etTypeChange = findViewById(R.id.id_etType_ChangeItem);
        etContentChange = findViewById(R.id.id_etContent_ChangeItem);
        etDateChange = findViewById(R.id.id_etDate_ChangeItem);
        btSaveChange = findViewById(R.id.id_btSave_ChangeItem);

        btSaveChange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onChange();
            }
        });

    }

    public void onChange(){

        String title = etTitleChange.getText().toString();
        String type = etTypeChange.getText().toString();
        String content = etContentChange.getText().toString();
        String date = etDateChange.getText().toString();

        Intent intent = new Intent(this, MainActivity.class);

        intent.putExtra("title", title);
        intent.putExtra("type", type);
        intent.putExtra("content", content);
        intent.putExtra("date", date);

        setResult(Activity.RESULT_OK);
        finish();
    }
}