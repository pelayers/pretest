package com.example.pretest;

import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter; // Import the ArrayAdapter class
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Spinner spinnerJenis, spinnerDari, spinnerKe;
    EditText edtInput;
    TextView txtHasil;

    String[] jenis = {"Panjang", "Suhu", "Berat"};
    String[] panjang = {"Meter", "Kilometer", "Centimeter"};
    String[] suhu = {"Celcius", "Fahrenheit", "Kelvin"};
    String[] berat = {"Kilogram", "Gram", "Ton"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        spinnerJenis = findViewById(R.id.spinnerJenis);
        spinnerDari = findViewById(R.id.spinnerDari);
        spinnerKe = findViewById(R.id.spinnerKe);
        edtInput = findViewById(R.id.edtInput);
        txtHasil = findViewById(R.id.txtHasil);

        spinnerJenis.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, jenis));

        spinnerJenis.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                if (position == 0) setSpinner(panjang);
                else if (position == 1) setSpinner(suhu);
                else setSpinner(berat);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        findViewById(R.id.btnConvert).setOnClickListener(v -> konversi());
    }

    void setSpinner(String[] data) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, data);
        spinnerDari.setAdapter(adapter);
        spinnerKe.setAdapter(adapter);
    }

    void konversi() {

        if (edtInput.getText().toString().trim().isEmpty()) {
            edtInput.setError("Nilai tidak boleh kosong");
            return;
        }

        double input;

        try {
            input = Double.parseDouble(edtInput.getText().toString());
        } catch (NumberFormatException e) {
            edtInput.setError("Input harus berupa angka");
            return;
        }

        if (spinnerDari.getSelectedItem().equals(spinnerKe.getSelectedItem())) {
            Toast.makeText(this, "Satuan tidak boleh sama", Toast.LENGTH_SHORT).show();
            return;
        }

        String dari = spinnerDari.getSelectedItem().toString();
        String ke = spinnerKe.getSelectedItem().toString();
        double hasil = input;

        if (spinnerJenis.getSelectedItem().equals("Panjang")) {
            if (dari.equals("Kilometer")) input *= 1000;
            if (dari.equals("Centimeter")) input /= 100;

            if (ke.equals("Kilometer")) hasil = input / 1000;
            else if (ke.equals("Centimeter")) hasil = input * 100;
            else hasil = input;
        }

        if (spinnerJenis.getSelectedItem().equals("Berat")) {
            if (dari.equals("Gram")) input /= 1000;
            if (dari.equals("Ton")) input *= 1000;

            if (ke.equals("Gram")) hasil = input * 1000;
            else if (ke.equals("Ton")) hasil = input / 1000;
            else hasil = input;
        }

        if (spinnerJenis.getSelectedItem().equals("Suhu")) {
            if (dari.equals("Celcius")) {
                if (ke.equals("Fahrenheit")) hasil = (input * 9 / 5) + 32;
                else if (ke.equals("Kelvin")) hasil = input + 273.15;
            }
            if (dari.equals("Fahrenheit")) {
                if (ke.equals("Celcius")) hasil = (input - 32) * 5 / 9;
                else if (ke.equals("Kelvin")) hasil = (input - 32) * 5 / 9 + 273.15;
            }
            if (dari.equals("Kelvin")) {
                if (ke.equals("Celcius")) hasil = input - 273.15;
                else if (ke.equals("Fahrenheit")) hasil = (input - 273.15) * 9 / 5 + 32;
            }
        }

        txtHasil.setText("Hasil: " + hasil);
    }
}