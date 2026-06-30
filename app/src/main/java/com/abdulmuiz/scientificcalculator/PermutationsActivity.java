package com.abdulmuiz.scientificcalculator;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.math.BigInteger;

public class PermutationsActivity extends AppCompatActivity {

    private EditText etN, etR;
    private TextView tvPermResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_permutations);

        etN = findViewById(R.id.etN);
        etR = findViewById(R.id.etR);
        tvPermResult = findViewById(R.id.tvPermResult);

        findViewById(R.id.btnNPr).setOnClickListener(v -> calculate("nPr"));
        findViewById(R.id.btnNCr).setOnClickListener(v -> calculate("nCr"));
        findViewById(R.id.btnFact).setOnClickListener(v -> calculate("fact"));
        findViewById(R.id.btnClearPerm).setOnClickListener(v -> {
            etN.setText("");
            etR.setText("");
            tvPermResult.setText("Result: -");
        });
    }

    private void calculate(String type) {
        try {
            String nStr = etN.getText().toString();
            if (nStr.isEmpty()) {
                Toast.makeText(this, "Enter n", Toast.LENGTH_SHORT).show();
                return;
            }
            int n = Integer.parseInt(nStr);

            if (type.equals("fact")) {
                tvPermResult.setText("Result: " + factorial(n).toString());
                return;
            }

            String rStr = etR.getText().toString();
            if (rStr.isEmpty()) {
                Toast.makeText(this, "Enter r", Toast.LENGTH_SHORT).show();
                return;
            }
            int r = Integer.parseInt(rStr);

            if (r > n) {
                Toast.makeText(this, "r cannot be greater than n", Toast.LENGTH_SHORT).show();
                return;
            }

            BigInteger result;
            if (type.equals("nPr")) {
                result = nPr(n, r);
                tvPermResult.setText("Result: " + result.toString());
            } else {
                result = nCr(n, r);
                tvPermResult.setText("Result: " + result.toString());
            }

        } catch (Exception e) {
            Toast.makeText(this, "Invalid Input", Toast.LENGTH_SHORT).show();
        }
    }

    private BigInteger factorial(int n) {
        BigInteger res = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            res = res.multiply(BigInteger.valueOf(i));
        }
        return res;
    }

    private BigInteger nPr(int n, int r) {
        return factorial(n).divide(factorial(n - r));
    }

    private BigInteger nCr(int n, int r) {
        return factorial(n).divide(factorial(r).multiply(factorial(n - r)));
    }
}
