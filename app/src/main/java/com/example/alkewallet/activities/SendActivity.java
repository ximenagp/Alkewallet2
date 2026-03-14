package com.example.alkewallet.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.alkewallet.R;

public class SendActivity extends AppCompatActivity {

    private EditText etAmount, etRecipient, etDescription;
    private Button btnSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_send);

        setupToolbar();
        initViews();
        setupClickListeners();
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.send_title);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        etAmount = findViewById(R.id.etAmount);
        etRecipient = findViewById(R.id.etRecipient);
        etDescription = findViewById(R.id.etDescription);
        btnSend = findViewById(R.id.btnSend);
    }

    private void setupClickListeners() {
        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String amount = etAmount.getText().toString();
                String recipient = etRecipient.getText().toString();

                if (amount.isEmpty() || recipient.isEmpty()) {
                    Toast.makeText(SendActivity.this,
                            R.string.error_empty_fields, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(SendActivity.this,
                            R.string.success_send, Toast.LENGTH_SHORT).show();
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