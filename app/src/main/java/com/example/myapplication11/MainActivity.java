package com.example.myapplication11;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText etBrand, etModel, etYear;
    private Button btnSubmit;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etBrand = findViewById(R.id.etBrand);
        etModel = findViewById(R.id.etModel);
        etYear = findViewById(R.id.etYear);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvResult = findViewById(R.id.tvResult);
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String brand = etBrand.getText().toString().trim();
                String model = etModel.getText().toString().trim();
                String yearString = etYear.getText().toString().trim();


                if (brand.isEmpty() || model.isEmpty() || yearString.isEmpty()) {
                    Toast.makeText(MainActivity.this, "BRak", Toast.LENGTH_SHORT).show();
                    return;
                }


                int productionYear = Integer.parseInt(yearString);


                Car myCar = new Car(brand, model, productionYear);


                tvResult.setText(myCar.getCarDetails());
            }
        });
    }
}