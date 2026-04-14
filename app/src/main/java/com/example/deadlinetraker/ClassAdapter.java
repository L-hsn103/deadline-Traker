package com.example.deadlinetraker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ClassAdapter extends RecyclerView.Adapter<ClassAdapter.ViewHolder> {

    private List<ClassModel> classList;

    public ClassAdapter(List<ClassModel> classList) {
        this.classList = classList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Ensure your XML file is named 'item_class.xml'
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_class, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ClassModel model = classList.get(position);

        // Concatenate Department and Batch
        String batchDeptInfo = (model.getDepartment() != null ? model.getDepartment() : "")
                + " - " + (model.getBatch() != null ? model.getBatch() : "");

        holder.tvBatch.setText(batchDeptInfo);
        holder.tvTitle.setText(model.getCourseName());
        holder.tvCode.setText(model.getCourseCode());

        // Listener for adding a task to this specific class
        holder.btnAdd.setOnClickListener(v -> {
            // Intent to TaskDetailsActivity can go here
        });
    }

    @Override
    public int getItemCount() {
        return (classList != null) ? classList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvBatch, tvTitle, tvCode;
        ImageView btnAdd;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBatch = itemView.findViewById(R.id.tv_batch_display);
            tvTitle = itemView.findViewById(R.id.tv_course_name_display);
            tvCode = itemView.findViewById(R.id.tv_course_code_display);
            btnAdd = itemView.findViewById(R.id.btn_add_task);
        }
    }
}