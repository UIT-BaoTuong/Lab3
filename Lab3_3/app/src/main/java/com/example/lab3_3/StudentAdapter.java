package com.example.lab3_3;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.ViewHolder> {
    Context context;
    List<Student> list;

    public StudentAdapter(Context context, List<Student> list) {
        this.context = context;
        this.list = list;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvMSSV, tvName, tvClass;

        public ViewHolder(View itemView) {
            super(itemView);
            tvMSSV = itemView.findViewById(R.id.tvMSSV);
            tvName = itemView.findViewById(R.id.tvName);
            tvClass = itemView.findViewById(R.id.tvClass);

            itemView.setOnClickListener(v -> {
                int pos = getAdapterPosition();
                Intent intent = new Intent(context, StudentDetailActivity.class);
                intent.putExtra("id", list.get(pos).getId());
                context.startActivity(intent);
            });
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_student, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Student s = list.get(position);
        holder.tvMSSV.setText("MSSV: " + s.getMssv());
        holder.tvName.setText("Họ tên: " + s.getName());
        holder.tvClass.setText("Lớp: " + s.getClassName());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
