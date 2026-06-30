package com.abdulmuiz.scientificcalculator;

import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MatrixActivity extends AppCompatActivity {

    private GridLayout gridMatrixA, gridMatrixB;
    private TextView tvMatrixResult;
    private int matrixSize = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_matrix);

        gridMatrixA = findViewById(R.id.gridMatrixA);
        gridMatrixB = findViewById(R.id.gridMatrixB);
        tvMatrixResult = findViewById(R.id.tvMatrixResult);

        findViewById(R.id.btn2x2).setOnClickListener(v -> setMatrixSize(2));
        findViewById(R.id.btn3x3).setOnClickListener(v -> setMatrixSize(3));
        findViewById(R.id.btn4x4).setOnClickListener(v -> setMatrixSize(4));

        findViewById(R.id.btnDet).setOnClickListener(v -> calculateDet());
        findViewById(R.id.btnTrans).setOnClickListener(v -> calculateTrans());
        findViewById(R.id.btnInv).setOnClickListener(v -> calculateInv());
        findViewById(R.id.btnAdd).setOnClickListener(v -> calculateOp("+"));
        findViewById(R.id.btnSub).setOnClickListener(v -> calculateOp("-"));
        findViewById(R.id.btnMul).setOnClickListener(v -> calculateOp("*"));
        findViewById(R.id.btnClearMatrix).setOnClickListener(v -> clearAll());

        setMatrixSize(2);
    }

    private void clearAll() {
        for (int i = 0; i < gridMatrixA.getChildCount(); i++) {
            ((EditText) gridMatrixA.getChildAt(i)).setText("");
            ((EditText) gridMatrixB.getChildAt(i)).setText("");
        }
        tvMatrixResult.setText("Result will appear here...");
    }

    private void calculateInv() {
        try {
            double[][] a = getMatrix(gridMatrixA);
            double det = determinant(a, matrixSize);
            if (det == 0) {
                tvMatrixResult.setText("Matrix A is singular (Det=0). Inverse doesn't exist.");
                return;
            }
            double[][] adj = adjoint(a);
            double[][] inv = new double[matrixSize][matrixSize];
            for (int i = 0; i < matrixSize; i++)
                for (int j = 0; j < matrixSize; j++)
                    inv[i][j] = adj[i][j] / det;
            displayResult(inv);
        } catch (Exception e) {
            Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show();
        }
    }

    private double[][] adjoint(double[][] m) {
        int n = m.length;
        double[][] adj = new double[n][n];
        if (n == 1) {
            adj[0][0] = 1;
            return adj;
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                double[][] sub = minor(m, i, j);
                adj[j][i] = Math.pow(-1, i + j) * determinant(sub, n - 1);
            }
        }
        return adj;
    }

    private void setMatrixSize(int size) {
        this.matrixSize = size;
        updateGrid(gridMatrixA, size);
        updateGrid(gridMatrixB, size);
    }

    private void updateGrid(GridLayout grid, int size) {
        grid.removeAllViews();
        grid.setColumnCount(size);
        grid.setRowCount(size);
        for (int i = 0; i < size * size; i++) {
            EditText et = new EditText(this);
            et.setHint("0");
            et.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL | InputType.TYPE_NUMBER_FLAG_SIGNED);
            et.setTextColor(getResources().getColor(R.color.white));
            et.setHintTextColor(getResources().getColor(R.color.text_grey));
            et.setGravity(Gravity.CENTER);
            et.setWidth(120);
            grid.addView(et);
        }
    }

    private double[][] getMatrix(GridLayout grid) {
        double[][] matrix = new double[matrixSize][matrixSize];
        for (int i = 0; i < grid.getChildCount(); i++) {
            EditText et = (EditText) grid.getChildAt(i);
            String val = et.getText().toString();
            matrix[i / matrixSize][i % matrixSize] = val.isEmpty() ? 0 : Double.parseDouble(val);
        }
        return matrix;
    }

    private void calculateDet() {
        try {
            double[][] a = getMatrix(gridMatrixA);
            double det = determinant(a, matrixSize);
            tvMatrixResult.setText("Determinant(A) = " + det);
        } catch (Exception e) {
            Toast.makeText(this, "Error in Matrix A", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateTrans() {
        try {
            double[][] a = getMatrix(gridMatrixA);
            double[][] res = new double[matrixSize][matrixSize];
            for (int i = 0; i < matrixSize; i++)
                for (int j = 0; j < matrixSize; j++)
                    res[j][i] = a[i][j];
            displayResult(res);
        } catch (Exception e) {
            Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateOp(String op) {
        try {
            double[][] a = getMatrix(gridMatrixA);
            double[][] b = getMatrix(gridMatrixB);
            double[][] res = new double[matrixSize][matrixSize];

            if (op.equals("+")) {
                for (int i = 0; i < matrixSize; i++)
                    for (int j = 0; j < matrixSize; j++)
                        res[i][j] = a[i][j] + b[i][j];
            } else if (op.equals("-")) {
                for (int i = 0; i < matrixSize; i++)
                    for (int j = 0; j < matrixSize; j++)
                        res[i][j] = a[i][j] - b[i][j];
            } else if (op.equals("*")) {
                for (int i = 0; i < matrixSize; i++) {
                    for (int j = 0; j < matrixSize; j++) {
                        for (int k = 0; k < matrixSize; k++) {
                            res[i][j] += a[i][k] * b[k][j];
                        }
                    }
                }
            }
            displayResult(res);
        } catch (Exception e) {
            Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show();
        }
    }

    private double determinant(double[][] m, int n) {
        if (n == 1) return m[0][0];
        if (n == 2) return m[0][0] * m[1][1] - m[0][1] * m[1][0];
        double res = 0;
        for (int j = 0; j < n; j++) {
            res += Math.pow(-1, j) * m[0][j] * determinant(minor(m, 0, j), n - 1);
        }
        return res;
    }

    private double[][] minor(double[][] m, int row, int col) {
        int n = m.length;
        double[][] res = new double[n - 1][n - 1];
        int r = 0;
        for (int i = 0; i < n; i++) {
            if (i == row) continue;
            int c = 0;
            for (int j = 0; j < n; j++) {
                if (j == col) continue;
                res[r][c] = m[i][j];
                c++;
            }
            r++;
        }
        return res;
    }

    private void displayResult(double[][] res) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < matrixSize; i++) {
            for (int j = 0; j < matrixSize; j++) {
                sb.append(String.format("%.2f  ", res[i][j]));
            }
            sb.append("\n");
        }
        tvMatrixResult.setText(sb.toString());
    }
}
