package com.example.bmi_calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText w,h;
    Button submit;
    TextView result;
    Toast tv;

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
        w=findViewById(R.id.weight);
        h=findViewById(R.id.height);
        submit=findViewById(R.id.button);
        result=findViewById(R.id.result);
        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double height = Double.parseDouble(h.getText().toString());
                double weight = Double.parseDouble(w.getText().toString());
                double c = weight / (height * height);
                if (height < 1.0 || height >= 2.50) {
                    Toast.makeText(MainActivity.this, "Height must be between 1.0–2.50 m", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (weight < 2 || weight > 300) {
                    Toast.makeText(MainActivity.this, "Weight must be between 2–300 kg", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (c<=0){
                    result.setText("please enter a valid range");
                } else if (c>0 && c<=10) {
                    result.setText("YOUR BMI : "+c+"\nYOUR STATUS : UNDERWEIGHT");

                }
                else if (c>10 && c<=20) {
                    result.setText("YOUR BMI : "+c+"\nYOUR STATUS : NORMAL WEIGHT");

                }
                else if (c>20 && c<=30) {
                    result.setText("YOUR BMI : "+c+"\nYOUR STATUS : OVERWEIGHT");

                }
                else if (c>30 && c<=40) {
                    result.setText("YOUR BMI : "+c+"\nYOUR STATUS : OBESITY");

                }
                else {
                    result.setText("INVALID RANGE!@!@##!@$#!@#$@#$");
                }
            }
        });


    }


}