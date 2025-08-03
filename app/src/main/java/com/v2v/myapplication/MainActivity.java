package com.v2v.myapplication; // IMPORTANT: Replace 'com.v2v.myapplication' with your actual package name

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class MainActivity extends AppCompatActivity {

    // UI elements
    private TextView tvTitle; // Added for the "MY CALCULATOR" title
    private EditText etNumber1;
    private EditText etNumber2;
    private TextView tvResult;
    private Button btnAdd, btnSubtract, btnMultiply, btnPercent, btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Link to your new XML layout

        // Initialize UI elements
        tvTitle = findViewById(R.id.tvTitle); // Initialize the new title TextView
        etNumber1 = findViewById(R.id.etNumber1);
        etNumber2 = findViewById(R.id.etNumber2);
        tvResult = findViewById(R.id.tvResult);
        btnAdd = findViewById(R.id.btnAdd);
        btnSubtract = findViewById(R.id.btnSubtract);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnPercent = findViewById(R.id.btnPercent);
        btnCalculate = findViewById(R.id.btnCalculate);

        // --- Set up OnClickListeners for all buttons ---
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateResult("+");
            }
        });

        btnSubtract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateResult("-");
            }
        });

        btnMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateResult("X");
            }
        });

        btnPercent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Percentage logic: if number2 is present, it's (num1 / 100) * num2. Otherwise, just num1 / 100.
                calculateResult("%");
            }
        });

        // The main CALCULATE button now acts as a clear/reset button for simplicity in this layout.
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearAll();
            }
        });

        // Initial setup for the result display
        tvResult.setText("Result");
    }

    /**
     * Retrieves numbers from EditText fields, performs calculation based on operator,
     * and displays the result in tvResult.
     */
    private void calculateResult(String operator) {
        String num1Str = etNumber1.getText().toString();
        String num2Str = etNumber2.getText().toString();

        if (num1Str.isEmpty() || num1Str.equals(".")) {
            tvResult.setText("Enter Number 1");
            return;
        }

        BigDecimal operand1;
        try {
            operand1 = new BigDecimal(num1Str);
        } catch (NumberFormatException e) {
            tvResult.setText("Invalid Number 1");
            return;
        }

        BigDecimal operand2 = BigDecimal.ZERO; // Default to zero if number2 is empty/invalid
        boolean isNumber2Provided = false;
        if (!num2Str.isEmpty() && !num2Str.equals(".")) {
            try {
                operand2 = new BigDecimal(num2Str);
                isNumber2Provided = true;
            } catch (NumberFormatException e) {
                tvResult.setText("Invalid Number 2");
                return;
            }
        }

        try {
            BigDecimal result;
            switch (operator) {
                case "+":
                    if (!isNumber2Provided) {
                        tvResult.setText("Enter Number 2"); return;
                    }
                    result = operand1.add(operand2);
                    break;
                case "-":
                    if (!isNumber2Provided) {
                        tvResult.setText("Enter Number 2"); return;
                    }
                    result = operand1.subtract(operand2);
                    break;
                case "X":
                    if (!isNumber2Provided) {
                        tvResult.setText("Enter Number 2"); return;
                    }
                    result = operand1.multiply(operand2);
                    break;
                case "/": // Standard division (not explicitly in screenshot, but included for completeness)
                    if (!isNumber2Provided) {
                        tvResult.setText("Enter Number 2"); return;
                    }
                    if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                        tvResult.setText("Divide by zero");
                        return;
                    }
                    result = operand1.divide(operand2, 10, RoundingMode.HALF_UP);
                    break;
                case "%":
                    // For percentage, if number2 is provided, calculate (num1 / 100) * num2
                    // If number2 is not provided, calculate num1 / 100
                    if (isNumber2Provided) {
                        result = operand1.divide(new BigDecimal(100), 10, RoundingMode.HALF_UP).multiply(operand2);
                    } else {
                        result = operand1.divide(new BigDecimal(100), 10, RoundingMode.HALF_UP);
                    }
                    break;
                default:
                    tvResult.setText("Invalid Op.");
                    return;
            }
            tvResult.setText(formatResult(result));
        } catch (ArithmeticException e) {
            tvResult.setText("Error: " + e.getMessage());
        } catch (Exception e) {
            tvResult.setText("Error");
            e.printStackTrace(); // Log the error for debugging
        }
    }

    /**
     * Formats the BigDecimal result to a string, removing trailing .0 if it's an integer.
     */
    private String formatResult(BigDecimal result) {
        if (result.remainder(BigDecimal.ONE).compareTo(BigDecimal.ZERO) == 0) {
            return result.toBigInteger().toString();
        } else {
            return result.stripTrailingZeros().toPlainString();
        }
    }

    /**
     * Clears all input fields and the result display.
     */
    private void clearAll() {
        etNumber1.setText("");
        etNumber2.setText("");
        tvResult.setText("Result");
    }
}
