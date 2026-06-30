package com.abdulmuiz.scientificcalculator;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StatisticsActivity extends AppCompatActivity {

    private EditText etDataPoints;
    private TextView tvStatsResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistics);

        etDataPoints = findViewById(R.id.etDataPoints);
        tvStatsResult = findViewById(R.id.tvStatsResult);

        findViewById(R.id.btnMean).setOnClickListener(v -> calculateStats("mean"));
        findViewById(R.id.btnMedian).setOnClickListener(v -> calculateStats("median"));
        findViewById(R.id.btnMode).setOnClickListener(v -> calculateStats("mode"));
        findViewById(R.id.btnRange).setOnClickListener(v -> calculateStats("range"));
        findViewById(R.id.btnVariance).setOnClickListener(v -> calculateStats("variance"));
        findViewById(R.id.btnStdDev).setOnClickListener(v -> calculateStats("stddev"));
        findViewById(R.id.btnClearStats).setOnClickListener(v -> {
            etDataPoints.setText("");
            tvStatsResult.setText("Results Console");
        });
    }

    private void calculateStats(String type) {
        try {
            String input = etDataPoints.getText().toString();
            if (input.isEmpty()) return;

            String[] parts = input.split("[,\\s]+");
            double[] data = new double[parts.length];
            for (int i = 0; i < parts.length; i++) {
                data[i] = Double.parseDouble(parts[i]);
            }

            double result = 0;
            String label = "";

            switch (type) {
                case "mean":
                    result = calculateMean(data);
                    label = "Mean";
                    break;
                case "median":
                    result = calculateMedian(data);
                    label = "Median";
                    break;
                case "mode":
                    tvStatsResult.setText("Mode: " + calculateMode(data));
                    return;
                case "range":
                    result = calculateRange(data);
                    label = "Range";
                    break;
                case "variance":
                    result = calculateVariance(data);
                    label = "Variance";
                    break;
                case "stddev":
                    result = Math.sqrt(calculateVariance(data));
                    label = "Std Dev";
                    break;
            }

            tvStatsResult.setText(label + ": " + String.format("%.4f", result));
        } catch (Exception e) {
            Toast.makeText(this, "Invalid Data Points", Toast.LENGTH_SHORT).show();
        }
    }

    private double calculateMean(double[] data) {
        double sum = 0;
        for (double d : data) sum += d;
        return sum / data.length;
    }

    private double calculateMedian(double[] data) {
        Arrays.sort(data);
        if (data.length % 2 == 0) {
            return (data[data.length / 2 - 1] + data[data.length / 2]) / 2.0;
        } else {
            return data[data.length / 2];
        }
    }

    private String calculateMode(double[] data) {
        Map<Double, Integer> counts = new HashMap<>();
        for (double d : data) {
            counts.put(d, counts.getOrDefault(d, 0) + 1);
        }
        int maxCount = Collections.max(counts.values());
        if (maxCount == 1 && data.length > 1) return "No Mode";
        List<Double> modes = new ArrayList<>();
        for (Map.Entry<Double, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == maxCount) modes.add(entry.getKey());
        }
        return modes.toString();
    }

    private double calculateRange(double[] data) {
        Arrays.sort(data);
        return data[data.length - 1] - data[0];
    }

    private double calculateVariance(double[] data) {
        double mean = calculateMean(data);
        double sumSq = 0;
        for (double d : data) sumSq += Math.pow(d - mean, 2);
        return sumSq / data.length;
    }
}
