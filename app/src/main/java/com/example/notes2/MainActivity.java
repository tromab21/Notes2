package com.example.notes2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SearchView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.notes2.beans.Note;
import com.example.notes2.bl.NoteAdapter;

import java.io.IOException;
import java.time.LocalDate;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvList;
    private NoteAdapter noteAdapter;

    private CheckBox cbSort;
    private RadioGroup rbg;
    private RadioButton rbAll, rbSchool, rbSport;
    private SearchView searchView;
    private Button btAdd;
    private ActivityResultLauncher<Intent> launcher;
    private ActivityResultLauncher<Intent> launcher2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvList = findViewById(R.id.id_rvList);
        cbSort = findViewById(R.id.id_cbSort);
        rbg = findViewById(R.id.id_rbg);
        rbAll = findViewById(R.id.id_rb1);
        rbSchool = findViewById(R.id.id_rb2);
        rbSport = findViewById(R.id.id_rb3);
        btAdd = findViewById(R.id.id_btAdd);
        searchView = findViewById(R.id.id_searchview);

        launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), this::getResult);
        launcher2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), this::getResult2);

        cbSort.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (isChecked){
                    noteAdapter.onSort();
                }else{
                    noteAdapter.resetList();
                }
            }
        });

        rbg.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                if (rbAll.isChecked()){
                    String type = "";
                    noteAdapter.filterList(type);
                }else if (rbSchool.isChecked()){
                    String type = "School";
                    noteAdapter.filterList(type);
                }else if (rbSport.isChecked()){
                    String type = "Sport";
                    noteAdapter.filterList(type);
                }
            }
        });

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextChange(String s) {
                noteAdapter.searchViewFilter(s);
                return true;
            }

            @Override
            public boolean onQueryTextSubmit(String query) {
                noteAdapter.searchViewFilter(query);
                return true;
            }
        });

        btAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onAdd();
            }
        });

        rvList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        try {
            noteAdapter = new NoteAdapter(this);
            rvList.setAdapter(noteAdapter);
            rvList.setLayoutManager(new LinearLayoutManager(this));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public void getResult(ActivityResult result){
        if (result.getResultCode() == Activity.RESULT_OK){

            Intent intent = result.getData();

            String title = intent.getStringExtra("title");
            String type = intent.getStringExtra("type");
            String content = intent.getStringExtra("content");
            String dateString = intent.getStringExtra("date");
            LocalDate date = LocalDate.parse(dateString, Note.DTF);

            Note note = new Note(title, type, date, content);
            noteAdapter.onAdd(note);

        }

    }

    public void onAdd(){
        Intent intent = new Intent(this, AddMainActivity.class);
        launcher.launch(intent);
    }

    public void getResult2(ActivityResult result){
        if (result.getResultCode() == Activity.RESULT_OK){

            Intent intent = new Intent();

            noteAdapter.getNoteList().get(intent.getIntExtra("position", 0)).setTitle(intent.getStringExtra("title"));
            noteAdapter.getNoteList().get(intent.getIntExtra("position", 0)).setType(intent.getStringExtra("type"));
            noteAdapter.getNoteList().get(intent.getIntExtra("position", 0)).setContent(intent.getStringExtra("content"));
            noteAdapter.getNoteList().get(intent.getIntExtra("position", 0)).setDate(LocalDate.parse(intent.getStringExtra("date")));
            RecyclerView.ViewHolder viewHolder = rvList.findViewHolderForAdapterPosition(intent.getIntExtra("position", 0));

        }
    }
}