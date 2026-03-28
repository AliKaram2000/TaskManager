package com.aeinae.taskmanager.view;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.aeinae.taskmanager.R;
import com.aeinae.taskmanager.models.Task;
import com.aeinae.taskmanager.utils.Priority;
import com.aeinae.taskmanager.viewmodel.TaskViewModel;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private Spinner spinnerPriority;
    private EditText etTitle;
    private EditText etDescription;
    private Button btnAdd;
    private Button btnAll;
    private Button btnHigh;
    private Button btnMedium;
    private Button btnLow;
    private TextView tvTasks;
    private TextView tvTotal;
    private TextView tvCompleted;
    private TextView tvPending;
    private EditText etTaskNumber;
    private Button btnToggle;
    private Button btnDelete;
    private TaskViewModel viewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        bindViews();
        viewModel = new ViewModelProvider(this).get(TaskViewModel.class);
        viewModel.getAllTasks().observe(this, tasks -> {refreshTaskList(tasks);});
        viewModel.getTotal().observe(this, total->{tvTotal.setText("Total: "+ total);});
        viewModel.getCompleted().observe(this, completed->{tvCompleted.setText("Completed: "+ completed);});
        viewModel.getPending().observe(this, pending->{tvPending.setText("Pending: "+ pending);});
        setupSpinner();
        btnAdd.setOnClickListener(v -> {
            String title = etTitle.getText().toString();
            String desc = etDescription.getText().toString();
            Priority prio = (Priority) spinnerPriority.getSelectedItem();
            viewModel.addTask(title, desc, prio);
            clearAllFields();
            });
        btnAll.setOnClickListener(v -> {
            viewModel.showTasks();
        });
        btnHigh.setOnClickListener(v -> {
            viewModel.filterByPriority(Priority.HIGH);
        });
        btnMedium.setOnClickListener(v -> {
            viewModel.filterByPriority(Priority.MEDIUM);
        });
        btnLow.setOnClickListener(v -> {
            viewModel.filterByPriority(Priority.LOW);
        });
        btnToggle.setOnClickListener(v -> {
            String id = etTaskNumber.getText().toString();
            viewModel.toggleTask(id);
         });
        btnDelete.setOnClickListener(v -> {
                String id = etTaskNumber.getText().toString();
                viewModel.deleteTask(id);
        });
    }
    private void setupSpinner() {
        ArrayAdapter<Priority> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                Priority.values()
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPriority.setAdapter(adapter);
    }
    private void bindViews() {
        // Input
        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        spinnerPriority = findViewById(R.id.spinnerPriority);
        btnAdd = findViewById(R.id.btnAdd);

        // Stats
        tvTotal = findViewById(R.id.tvTotal);
        tvCompleted = findViewById(R.id.tvCompleted);
        tvPending = findViewById(R.id.tvPending);

        // Filters
        btnAll = findViewById(R.id.btnAll);
        btnHigh = findViewById(R.id.btnHigh);
        btnMedium = findViewById(R.id.btnMedium);
        btnLow = findViewById(R.id.btnLow);

        // Toggle / Delete
        etTaskNumber = findViewById(R.id.etTaskNumber);
        btnToggle = findViewById(R.id.btnToggle);
        btnDelete = findViewById(R.id.btnDelete);

        // Task List
        tvTasks = findViewById(R.id.tvTasks);
    }
    private void refreshTaskList(List<Task> tasks) {
        if (tasks.isEmpty()) {
            tvTasks.setText("No tasks yet...");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tasks.size(); i++) {
            sb.append((i + 1)).append(". ").append(tasks.get(i).toString());
            if (i < tasks.size() - 1) sb.append("\n");
        }
        tvTasks.setText(sb.toString());
    }
    private void clearAllFields(){
        etTitle.setText("");
        etDescription.setText("");
    }
}
