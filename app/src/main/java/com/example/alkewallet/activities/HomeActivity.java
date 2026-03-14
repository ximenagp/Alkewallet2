package com.example.alkewallet.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.alkewallet.R;
import com.google.android.material.card.MaterialCardView;

public class HomeActivity extends AppCompatActivity {

    public TextView tvBalance;
    private MaterialCardView cardSendMoney, cardRequestMoney, cardProfile;
    private Button btnViewAll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initViews();
        setupToolbar();
        setupClickListeners();
        loadData();
    }

    private void initViews() {
        tvBalance = findViewById(R.id.tvBalance);
        cardSendMoney = findViewById(R.id.cardSendMoney);
        cardRequestMoney = findViewById(R.id.cardRequestMoney);
        cardProfile = findViewById(R.id.cardProfile);
        btnViewAll = findViewById(R.id.btnViewAll);
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.app_name);
        }
    }

    private void setupClickListeners() {
        if (cardSendMoney != null) {
            cardSendMoney.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(HomeActivity.this, SendActivity.class));
                }
            });
        }

        if (cardRequestMoney != null) {
            cardRequestMoney.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(HomeActivity.this, RequestActivity.class));
                }
            });
        }

        if (cardProfile != null) {
            cardProfile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(HomeActivity.this, ProfileActivity.class));
                }
            });
        }

        if (btnViewAll != null) {
            btnViewAll.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Simular navegación a todas las tarjetas
                }
            });
        }
    }

    private void loadData() {
        if (tvBalance != null) {
            tvBalance.setText("$ 1250,75");
        }
    }
}