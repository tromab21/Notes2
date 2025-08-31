package com.example.notes2.bl;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.notes2.R;
import com.example.notes2.beans.Note;
import com.example.notes2.io.FileAccess;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class NoteAdapter extends RecyclerView.Adapter<NoteHolder> {

    private LayoutInflater inflater;

    private List<Note> noteList;
    private List<Note> allNoteList;

    public NoteAdapter(Context ctx) throws IOException {
        this.inflater = LayoutInflater.from(ctx);
        allNoteList = FileAccess.loadNotes(ctx);
        noteList = new ArrayList<>(allNoteList);
    }

    @NonNull
    @Override
    public NoteHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.note, parent, false);
        NoteHolder noteHolder = new NoteHolder(view);
        return noteHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull NoteHolder holder, int position) {
        Note note = noteList.get(position);
        holder.getTvTitle().setText(note.getTitle());
        holder.getTvType().setText(note.getType());
        holder.getTvContent().setText(note.getContent());
        holder.getTvDate().setText(note.getDate().format(Note.DTF));
    }

    @Override
    public int getItemCount() {
        return noteList.size();
    }

    public void onAdd(Note note){
        noteList.add(note);
        allNoteList.add(note);
        notifyDataSetChanged();
    }

    public void onSort(){
        noteList = noteList
                .stream()
                .sorted(Comparator.comparing(Note::getTitle))
                .collect(Collectors.toList());

        notifyDataSetChanged();
    }

    public void resetList(){
        noteList = new ArrayList<>(allNoteList);
        notifyDataSetChanged();
    }

    public void filterList(String type){
        noteList = new ArrayList<>(allNoteList);
        if (type.isEmpty()){
            noteList.clear();
            noteList.addAll(allNoteList);
        }else{
            noteList = noteList
                    .stream()
                    .filter(note -> note.getType().equals(type))
                    .collect(Collectors.toList());
        }
        notifyDataSetChanged();
    }

    public void searchViewFilter(String query){
        if (query.isEmpty()){
            noteList.clear();
            noteList.addAll(allNoteList);
        }else{
            noteList = noteList
                    .stream()
                    .filter(note -> note.getTitle().toLowerCase().startsWith(query.toLowerCase()))
                    .collect(Collectors.toList());
        }
        notifyDataSetChanged();
    }

    public List<Note> getNoteList() {
        return noteList;
    }
}
