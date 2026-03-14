package com.example.alkewallet.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.alkewallet.R;
import com.google.android.material.textfield.TextInputEditText;

public class RequestActivity extends AppCompatActivity {

    private TextInputEditText etAmount, etFrom, etConcept;
    private Button btnRequest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request);

        setupToolbar();
        initViews();
        setupClickListeners();
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.request_title);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        etAmount = findViewById(R.id.etAmount);
        etFrom = findViewById(R.id.etFrom);
        etConcept = findViewById(R.id.etConcept);
        btnRequest = findViewById(R.id.btnRequest);
    }

    private void setupClickListeners() {
        btnRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String amount = etAmount.getText().toString();
                String from = etFrom.getText().toString();

                if (amount.isEmpty() || from.isEmpty()) {
                    Toast.makeText(RequestActivity.this,
                            R.string.error_empty_fields, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(RequestActivity.this,
                            R.string.success_request, Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}