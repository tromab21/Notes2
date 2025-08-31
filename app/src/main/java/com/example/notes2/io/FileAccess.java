package com.example.notes2.io;

import android.content.Context;
import android.content.res.AssetManager;

import com.example.notes2.beans.Note;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.Collectors;

public class FileAccess {

    public static List<Note> loadNotes(Context ctx) throws IOException {

        AssetManager am = ctx.getAssets();

        InputStream is = am.open("notes.csv");

        InputStreamReader isr = new InputStreamReader(is);

        List<Note> notes = new BufferedReader(isr)
                .lines()
                .skip(1)
                .map(Note::new)
                .collect(Collectors.toList());

        return notes;
    }
}
