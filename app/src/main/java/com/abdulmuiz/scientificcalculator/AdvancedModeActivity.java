package com.abdulmuiz.scientificcalculator;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class AdvancedModeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_advanced_mode);

        MaterialCardView cardMatrixLab = findViewById(R.id.cardMatrixLab);
        MaterialCardView cardStatistics = findViewById(R.id.cardStatistics);
        MaterialCardView cardPermutations = findViewById(R.id.cardPermutations);

        cardMatrixLab.setOnClickListener(v -> {
            Intent intent = new Intent(AdvancedModeActivity.this, MatrixActivity.class);
            startActivity(intent);
        });

        cardStatistics.setOnClickListener(v -> {
            Intent intent = new Intent(AdvancedModeActivity.this, StatisticsActivity.class);
            startActivity(intent);
        });

        cardPermutations.setOnClickListener(v -> {
            Intent intent = new Intent(AdvancedModeActivity.this, PermutationsActivity.class);
            startActivity(intent);
        });
    }
}
