package com.abdulmuiz.scientificcalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private StringBuilder currentInput = new StringBuilder();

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

        tvDisplay = findViewById(R.id.tvDisplay);
        GridLayout buttonGrid = findViewById(R.id.buttonGrid);
        Button btnAdvancedMode = findViewById(R.id.btnAdvancedMode);

        btnAdvancedMode.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdvancedModeActivity.class);
            startActivity(intent);
        });

        for (int i = 0; i < buttonGrid.getChildCount(); i++) {
            View child = buttonGrid.getChildAt(i);
            if (child instanceof Button) {
                Button button = (Button) child;
                button.setOnClickListener(this::onButtonClick);
            }
        }
    }

    private void onButtonClick(View view) {
        Button button = (Button) view;
        String text = button.getText().toString();

        switch (text) {
            case "AC":
                currentInput.setLength(0);
                tvDisplay.setText("0");
                break;
            case "⌫":
                if (currentInput.length() > 0) {
                    currentInput.deleteCharAt(currentInput.length() - 1);
                    tvDisplay.setText(currentInput.length() > 0 ? currentInput.toString() : "0");
                }
                break;
            case "=":
                evaluateExpression();
                break;
            case "x²":
                currentInput.append("^2");
                tvDisplay.setText(currentInput.toString());
                break;
            case "π":
                currentInput.append("pi");
                tvDisplay.setText(currentInput.toString());
                break;
            case "÷":
                currentInput.append("/");
                tvDisplay.setText(currentInput.toString());
                break;
            case "×":
                currentInput.append("*");
                tvDisplay.setText(currentInput.toString());
                break;
            case "%":
                currentInput.append("/100");
                tvDisplay.setText(currentInput.toString());
                break;
            case "sin":
            case "cos":
            case "tan":
            case "log":
            case "sinh":
            case "cosh":
            case "tanh":
                currentInput.append(text).append("(");
                tvDisplay.setText(currentInput.toString());
                break;
            case "√":
                currentInput.append("sqrt(");
                tvDisplay.setText(currentInput.toString());
                break;
            default:
                currentInput.append(text);
                tvDisplay.setText(currentInput.toString());
                break;
        }
    }

    private void evaluateExpression() {
        try {
            String expressionText = currentInput.toString();
            if (expressionText.isEmpty()) return;

            Expression expression = new ExpressionBuilder(expressionText).build();
            double result = expression.evaluate();

            // Format result
            String resultStr;
            if (result == (long) result) {
                resultStr = String.format("%d", (long) result);
            } else {
                resultStr = String.format("%s", result);
            }

            tvDisplay.setText(resultStr);
            currentInput.setLength(0);
            currentInput.append(resultStr);
        } catch (Exception e) {
            Toast.makeText(this, "Invalid Expression", Toast.LENGTH_SHORT).show();
        }
    }
}
