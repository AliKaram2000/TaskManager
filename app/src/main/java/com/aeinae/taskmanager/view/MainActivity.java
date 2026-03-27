package com.aeinae.taskmanager.view;

import android.os.Bundle;
import android.view.View;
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
import com.aeinae.taskmanager.utils.Priority;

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

    private void bindViews(View view) {
        // Input
        etTitle = view.findViewById(R.id.etTitle);
        etDescription = view.findViewById(R.id.etDescription);
        spinnerPriority = view.findViewById(R.id.spinnerPriority);
        btnAdd = view.findViewById(R.id.btnAdd);

        // Stats
        tvTotal = view.findViewById(R.id.tvTotal);
        tvCompleted = view.findViewById(R.id.tvCompleted);
        tvPending = view.findViewById(R.id.tvPending);

        // Filters
        btnAll = view.findViewById(R.id.btnAll);
        btnHigh = view.findViewById(R.id.btnHigh);
        btnMedium = view.findViewById(R.id.btnMedium);
        btnLow = view.findViewById(R.id.btnLow);

        // Task List
        tvTasks = view.findViewById(R.id.tvTasks);
    }
}