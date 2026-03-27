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

import com.aeinae.taskmanager.R;
import com.aeinae.taskmanager.models.Task;
import com.aeinae.taskmanager.presenter.TaskPresenter;
import com.aeinae.taskmanager.utils.Priority;

import java.util.List;

public class MainActivity extends AppCompatActivity implements TaskView {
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
    private TaskPresenter presenter;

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
        presenter = new TaskPresenter(this);
        setupSpinner();
        btnAdd.setOnClickListener(v -> {
            String title = etTitle.getText().toString();
            String desc = etDescription.getText().toString();
            Priority prio = (Priority) spinnerPriority.getSelectedItem();
            presenter.addTask(title, desc, prio);
            });
        btnAll.setOnClickListener(v -> {
            presenter.displayAllTasks();
        });
        btnHigh.setOnClickListener(v -> {
            presenter.filterByPriority(Priority.HIGH);
        });
        btnMedium.setOnClickListener(v -> {
            presenter.filterByPriority(Priority.MEDIUM);
        });
        btnLow.setOnClickListener(v -> {
            presenter.filterByPriority(Priority.LOW);
        });
        btnToggle.setOnClickListener(v -> {
            String id = etTaskNumber.getText().toString();
            presenter.toggleTask(id);
         });
        btnDelete.setOnClickListener(v -> {
                String id = etTaskNumber.getText().toString();
                presenter.deleteTask(id);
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
    @Override
    public void displayAllTasks(List<Task> tasks) {
        refreshTaskList(tasks);
    }
    @Override
    public void clearFields() {
        etTitle.setText("");
        etDescription.setText("");
        etTaskNumber.setText("");
    }
    @Override
    public void updateStates(int total, int completed, int pending) {
        tvTotal.setText("Total: "+total);
        tvCompleted.setText("Completed: " + completed);
        tvPending.setText("Pending: " + pending);
    }
    @Override
    public void showError(String message) {

    }
}
