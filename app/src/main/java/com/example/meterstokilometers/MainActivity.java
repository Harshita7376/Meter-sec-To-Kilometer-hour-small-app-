package com.example.meterstokilometers;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
    public void Meter(View v){
    EditText num1=findViewById(R.id.input);
    float Ms=Float.parseFloat(num1.getText().toString());
    TextView num2=findViewById(R.id.output);
    num2.setText(""+Ms*3.6);
        Toast.makeText(this, ""+Ms*3.6, Toast.LENGTH_LONG).show();
    }
}