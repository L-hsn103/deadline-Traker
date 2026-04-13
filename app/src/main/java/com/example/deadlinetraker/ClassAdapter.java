package com.example.deadlinetraker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ClassAdapter extends RecyclerView.Adapter<ClassAdapter.ViewHolder> {
    List<ClassModel> classList;

    public ClassAdapter(List<ClassModel> classList) {
        this.classList = classList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_class_box, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ClassModel model = classList.get(position);
        holder.batch.setText(model.batch);
        holder.title.setText(model.title);
        holder.code.setText(model.code);
    }

    @Override
    public int getItemCount() { return classList.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView batch, title, code;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            batch = itemView.findViewById(R.id.tv_batch_display);
            title = itemView.findViewById(R.id.tv_title_display);
            code = itemView.findViewById(R.id.tv_code_display);
        }
    }
}