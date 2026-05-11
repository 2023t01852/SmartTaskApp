package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class TodoActivity extends AppCompatActivity {

    ImageButton addBtn, backBtn;
    ImageView profileIcon, codeIcon, calendarIcon;
    LinearLayout todoContainer;
    ArrayList<String> todoList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_todo);

        addBtn = findViewById(R.id.addBtn);
        backBtn = findViewById(R.id.backBtn);
        profileIcon = findViewById(R.id.profileIcon);
        codeIcon = findViewById(R.id.codeIcon);
        calendarIcon = findViewById(R.id.calendarIcon);
        todoContainer = findViewById(R.id.todoContainer);

        todoList = new ArrayList<>();
        // Adding initial items to match the previous look
        todoList.add("To-do item 1");
        todoList.add("To-do item 2");
        todoList.add("To-do item 3");
        todoList.add("To-do item 4");

        renderTodoList();

        profileIcon.setOnClickListener(v -> {
            Intent intent = new Intent(TodoActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

        codeIcon.setOnClickListener(v -> {
            Intent intent = new Intent(TodoActivity.this, AboutActivity.class);
            startActivity(intent);
        });

        backBtn.setOnClickListener(v -> finish());

        calendarIcon.setOnClickListener(v -> Toast.makeText(this, "Calendar clicked", Toast.LENGTH_SHORT).show());

        if (addBtn != null) {
            addBtn.setOnClickListener(v -> showAddTodoDialog());
        }
    }

    private void renderTodoList() {
        todoContainer.removeAllViews();
        for (int i = 0; i < todoList.size(); i++) {
            final int index = i;
            View itemView = LayoutInflater.from(this).inflate(R.layout.item_todo, todoContainer, false);
            
            TextView tvTaskName = itemView.findViewById(R.id.tvTaskName);
            ImageButton btnEdit = itemView.findViewById(R.id.btnEdit);
            ImageButton btnDelete = itemView.findViewById(R.id.btnDelete);

            tvTaskName.setText(todoList.get(i));

            btnEdit.setOnClickListener(v -> showEditTodoDialog(index));
            btnDelete.setOnClickListener(v -> showDeleteTodoDialog(index));

            todoContainer.addView(itemView);
        }
    }

    private void showAddTodoDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_custom, null);
        builder.setView(view);

        AlertDialog dialog = builder.create();
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        EditText etTodoTask = view.findViewById(R.id.etTodoTask);
        Button btnOk = view.findViewById(R.id.btnOk);
        Button btnCancel = view.findViewById(R.id.btnCancel);

        btnOk.setOnClickListener(v -> {
            String task = etTodoTask.getText().toString().trim();
            if (!task.isEmpty()) {
                todoList.add(task);
                renderTodoList();
                dialog.dismiss();
            } else {
                Toast.makeText(this, "Please enter a task", Toast.LENGTH_SHORT).show();
            }
        });
        
        btnCancel.setOnClickListener(v -> dialog.dismiss());

        dialog.show();

        if (dialog.getWindow() != null) {
            int width = (int)(getResources().getDisplayMetrics().widthPixels * 0.85);
            dialog.getWindow().setLayout(width, android.view.WindowManager.LayoutParams.WRAP_CONTENT);
            dialog.getWindow().setGravity(android.view.Gravity.CENTER);
        }
    }

    private void showEditTodoDialog(final int index) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_edit_todo, null);
        builder.setView(view);

        AlertDialog dialog = builder.create();
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        EditText etEditTodoTask = view.findViewById(R.id.etEditTodoTask);
        etEditTodoTask.setText(todoList.get(index));
        
        Button btnOk = view.findViewById(R.id.btnOk);
        Button btnCancel = view.findViewById(R.id.btnCancel);

        btnOk.setOnClickListener(v -> {
            String task = etEditTodoTask.getText().toString().trim();
            if (!task.isEmpty()) {
                todoList.set(index, task);
                renderTodoList();
                dialog.dismiss();
            } else {
                Toast.makeText(this, "Please enter a task", Toast.LENGTH_SHORT).show();
            }
        });
        
        btnCancel.setOnClickListener(v -> dialog.dismiss());

        dialog.show();

        if (dialog.getWindow() != null) {
            int width = (int)(getResources().getDisplayMetrics().widthPixels * 0.85);
            dialog.getWindow().setLayout(width, android.view.WindowManager.LayoutParams.WRAP_CONTENT);
            dialog.getWindow().setGravity(android.view.Gravity.CENTER);
        }
    }

    private void showDeleteTodoDialog(final int index) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_delete_todo, null);
        builder.setView(view);

        AlertDialog dialog = builder.create();
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        Button btnYes = view.findViewById(R.id.btnYes);
        Button btnNo = view.findViewById(R.id.btnNo);

        btnYes.setOnClickListener(v -> {
            todoList.remove(index);
            renderTodoList();
            dialog.dismiss();
        });
        
        btnNo.setOnClickListener(v -> dialog.dismiss());

        dialog.show();

        if (dialog.getWindow() != null) {
            int width = (int)(getResources().getDisplayMetrics().widthPixels * 0.85);
            dialog.getWindow().setLayout(width, android.view.WindowManager.LayoutParams.WRAP_CONTENT);
            dialog.getWindow().setGravity(android.view.Gravity.CENTER);
        }
    }
}
