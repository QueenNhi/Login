package com.example.login;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    EditText edtA, edtB;
    Button btnCong, btnTru, btnNhan, btnChia;
    TextView txtKq;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        // Ánh xạ
        edtA = findViewById(R.id.edt_soA);
        edtB = findViewById(R.id.edt_soB);
        txtKq = findViewById(R.id.txt_ketqua);
        btnCong = findViewById(R.id.btn_cong);

        // Ví dụ phép cộng
        btnCong.setOnClickListener(v -> {
            double a = Double.parseDouble(edtA.getText().toString());
            double b = Double.parseDouble(edtB.getText().toString());
            txtKq.setText("Kết quả: " + (a + b));
        });
    }
}