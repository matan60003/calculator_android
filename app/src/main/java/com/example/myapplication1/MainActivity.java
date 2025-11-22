package com.example.myapplication1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView result ;
    char ch;
    int num1;
    int num2;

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

        result = findViewById(R.id.textViewResult);
        result.setText("");

    }

    public void funcNumButton(View view) {

        Button button = (Button) view ;
        String str = button.getText().toString();
        result.append(str) ;
    }

    public void oppFunc(View view) {

        Button button = (Button) view ;
        ch  = button.getText().toString().charAt(0);
        num1 = Integer.parseInt(result.getText().toString());
        result.setText((""));
    }

    public void equalFunc(View view) {

        double res = 0;
        Button button = (Button) view ;
        num2 = Integer.parseInt(result.getText().toString());

        switch (ch) {
            case '+':
                res = num1 + num2;
                break;
            case '-':
                res = num1 - num2;
                break;
            case 'X':
                res = num1 * num2;
                break;
            case '/':
                res = num1 / num2;
                break;
        }
        result.setText(res + "");

        }
    }


