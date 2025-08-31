package com.example.notes2.bl;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.notes2.R;

public class NoteHolder extends RecyclerView.ViewHolder {

    private TextView tvTitle;
    private TextView tvType;
    private TextView tvContent;
    private TextView tvDate;

    public NoteHolder(@NonNull View itemView) {
        super(itemView);

        tvTitle = itemView.findViewById(R.id.tv_title);
        tvType = itemView.findViewById(R.id.tv_type);
        tvContent = itemView.findViewById(R.id.tv_content);
        tvDate = itemView.findViewById(R.id.tv_date);
    }

    public TextView getTvTitle() {
        return tvTitle;
    }

    public TextView getTvType() {
        return tvType;
    }

    public TextView getTvContent() {
        return tvContent;
    }

    public TextView getTvDate() {
        return tvDate;
    }
}
