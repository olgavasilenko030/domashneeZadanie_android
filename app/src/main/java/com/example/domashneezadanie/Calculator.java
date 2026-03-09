package com.example.domashneezadanie;

import android.os.Bundle;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class Calculator extends AppCompatActivity {
    EditText display;
    private double firstValue = 0;
    private String currentOperation = "";
    private boolean isNewOperation = true; // Чтобы очищать экран после нажатия на "

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculator);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
    }

    void init() {

        // 1. Находим дисплей
        display = findViewById(R.id.display);
        // Запрещаем вызов системной клавиатуры при клике
        display.setShowSoftInputOnFocus(false);


        // 2. Инициализируем кнопки операций (+, -, *, /, =)


        android.widget.Button btnDivision = findViewById(R.id.op_division);
        btnDivision.setOnClickListener(v -> {
            firstValue = Double.parseDouble(display.getText().toString());
            currentOperation = "/";
            isNewOperation = true;
        });


        android.widget.Button btnMultiplication = findViewById(R.id.op_multiplication);
        btnMultiplication.setOnClickListener(v -> {
            firstValue = Double.parseDouble(display.getText().toString());
            currentOperation = "*";
            isNewOperation = true;
        });


        android.widget.Button btnMinus = findViewById(R.id.op_minus);
        btnMinus.setOnClickListener(v -> {
            firstValue = Double.parseDouble(display.getText().toString());
            currentOperation = "-";
            isNewOperation = true;
        });

        android.widget.Button btnPlus = findViewById(R.id.op_plus);
        btnPlus.setBackgroundTintList(null);
        btnPlus.setOnClickListener(v -> {
            firstValue = Double.parseDouble(display.getText().toString());
            currentOperation = "+";
            isNewOperation = true;
        });

        /*android.widget.Button btnEqual = findViewById(R.id.op_equal);
        btnEqual.setOnClickListener(v -> display.append("="));*/


        // 3. Инициализируем цифры (0-9)
        android.widget.Button btn7 = findViewById(R.id.digit_7);
        btn7.setOnClickListener(v -> {
            if (isNewOperation) {
                display.setText("7");
                isNewOperation = false;
            } else {
                display.append("7");
            }
        });


        android.widget.Button btn8 = findViewById(R.id.digit_8);
        btn8.setOnClickListener(v -> {
            if (isNewOperation) {
                display.setText("8");
                isNewOperation = false;
            } else {
                display.append("8");
            }
        });


        android.widget.Button btn9 = findViewById(R.id.digit_9);
        btn9.setOnClickListener(v -> {
            if (isNewOperation) {
                display.setText("9");
                isNewOperation = false;
            } else {
                display.append("9");
            }
        });

        android.widget.Button btn4 = findViewById(R.id.digit_4);
        btn4.setOnClickListener(v -> {
            if (isNewOperation) {
                display.setText("4");
                isNewOperation = false;
            } else {
                display.append("4");
            }
        });

        android.widget.Button btn5 = findViewById(R.id.digit_5);
        btn5.setOnClickListener(v -> {
            if (isNewOperation) {
                display.setText("5");
                isNewOperation = false;
            } else {
                display.append("5");
            }
        });

        android.widget.Button btn6 = findViewById(R.id.digit_6);
        btn6.setOnClickListener(v -> {
            if (isNewOperation) {
                display.setText("6");
                isNewOperation = false;
            } else {
                display.append("6");
            }
        });

        android.widget.Button btn1 = findViewById(R.id.digit_1);
        btn1.setOnClickListener(v -> {
            if (isNewOperation) {
                display.setText("1");
                isNewOperation = false;
            } else {
                display.append("1");
            }
        });

        android.widget.Button btn2 = findViewById(R.id.digit_2);
        btn2.setOnClickListener(v -> {
            if (isNewOperation) {
                display.setText("2");
                isNewOperation = false;
            } else {
                display.append("2");
            }
        });

        android.widget.Button btn3 = findViewById(R.id.digit_3);
        btn3.setOnClickListener(v -> {
            if (isNewOperation) {
                display.setText("3");
                isNewOperation = false;
            } else {
                display.append("3");
            }
        });

        android.widget.Button btn0 = findViewById(R.id.digit_0);
        btn0.setOnClickListener(v -> {
            if (isNewOperation) {
                display.setText("0");
                isNewOperation = false;
            } else {
                display.append("0");
            }
        });

        android.widget.Button btnDot = findViewById(R.id.op_dot);
        btnDot.setOnClickListener(v -> {
            String currentText = display.getText().toString();

            // Если начали вводить новое число с точки, пишем "0."
            if (isNewOperation || currentText.isEmpty()) {
                display.setText("0.");
                isNewOperation = false;
            }
            // Если точки еще нет в числе, добавляем её
            else if (!currentText.contains(".")) {
                display.append(".");
            }
        });

        // 4. Кнопка очистки (C)
        android.widget.Button btnClear = findViewById(R.id.op_clear);
        btnClear.setOnClickListener(v -> display.setText("0"));
        setupEqualButton();


        // 5. Кнопка положительное\отрицательное (+/-)
        android.widget.Button btnPlusMinus = findViewById(R.id.op_plus_minus);
        if (btnPlusMinus != null) {
            btnPlusMinus.setOnClickListener(v -> {
                String currentText = display.getText().toString();

                // Если на экране пусто или просто "0", ничего не делаем
                if (currentText.isEmpty() || currentText.equals("0")) return;

                // Превращаем текст в число, меняем знак и обратно в текст
                double value = Double.parseDouble(currentText);
                value = value * -1;

                // Выводим красиво (без .0 если число целое)
                if (value % 1 == 0) {
                    display.setText(String.valueOf((int) value));
                } else {
                    display.setText(String.valueOf(value));
                }
            });
        }

        // 6. Кнопка процент (%)
        android.widget.Button btnPercent = findViewById(R.id.op_percent);
        if (btnPercent != null) {
            btnPercent.setOnClickListener(v -> {
                String currentText = display.getText().toString();

                // Если на экране пусто или 0, ничего не делаем
                if (currentText.isEmpty() || currentText.equals("0")) return;

                double value = Double.parseDouble(currentText);
                value = value / 100; // Делим на 100

                // Выводим результат
                display.setText(String.valueOf(value));

                // После процента обычно вводят операцию или новое число
                isNewOperation = true;
            });
        }
    }

    private void setupEqualButton() {
        android.widget.Button btnEqual = findViewById(R.id.op_equal);
        if (btnEqual != null) {
            btnEqual.setBackgroundTintList(null); // Убираем фиолетовый
            btnEqual.setOnClickListener(v -> {
                String currentText = display.getText().toString();
                if (currentText.isEmpty() || currentOperation.isEmpty()) return;

                double secondValue = Double.parseDouble(currentText);
                double result = 0;

                switch (currentOperation) {
                    case "+":
                        result = firstValue + secondValue;
                        break;
                    case "-":
                        result = firstValue - secondValue;
                        break;
                    case "*":
                        result = firstValue * secondValue;
                        break;
                    case "/":
                        if (secondValue != 0) result = firstValue / secondValue;
                        else {
                            display.setText("Error");
                            return;
                        }
                        break;
                }

                // Вывод: убираем лишний ".0", если число целое
                if (result % 1 == 0) display.setText(String.valueOf((int) result));
                else display.setText(String.valueOf(result));

                isNewOperation = true; // Подготовка к следующему вводу
            });
        }
    }
}