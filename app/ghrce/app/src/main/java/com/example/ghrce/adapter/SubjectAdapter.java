package com.example.ghrce.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ghrce.R;

import java.util.List;

public class SubjectAdapter extends RecyclerView.Adapter<SubjectAdapter.SubjectViewHolder> {

    private List<String> list;
    private OnItemClickListener onClick;

    // Constructor
    public SubjectAdapter(List<String> list, OnItemClickListener onClick) {
        this.list = list;
        this.onClick = onClick;
    }

    // ViewHolder class
    public static class SubjectViewHolder extends RecyclerView.ViewHolder {
        TextView tvSubject;

        public SubjectViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSubject = itemView.findViewById(R.id.tvSubject);
        }
    }

    @NonNull
    @Override
    public SubjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_subject, parent, false);
        return new SubjectViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SubjectViewHolder holder, int position) {
        final String subject = list.get(position);
        holder.tvSubject.setText(subject);

        holder.itemView.setOnClickListener(v -> {
            if (onClick != null) {
                onClick.onItemClick(subject);
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    // Interface for click callback
    public interface OnItemClickListener {
        void onItemClick(String subject);
    }
}
