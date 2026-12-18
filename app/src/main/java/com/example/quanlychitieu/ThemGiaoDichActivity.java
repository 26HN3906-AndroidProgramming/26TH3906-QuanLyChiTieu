package com.example.quanlychitieu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ThemGiaoDichActivity extends AppCompatActivity {

    RadioButton rbChi, rbThu;
    EditText edtTenKhoan, edtSoTien, edtNgayGD;
    Button btnHuy, btnLuuGD;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_them_giao_dich);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TimDieuKhien();

        String ngayHomNay = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
        edtNgayGD.setText(ngayHomNay);

        btnHuy.setOnClickListener(v -> finish());

        btnLuuGD.setOnClickListener(v -> xuLyLuu());
    }

    void TimDieuKhien() {
        rbChi = findViewById(R.id.rbChi);
        rbThu = findViewById(R.id.rbThu);
        edtTenKhoan = findViewById(R.id.edtTenKhoan);
        edtSoTien = findViewById(R.id.edtSoTien);
        edtNgayGD = findViewById(R.id.edtNgayGD);
        btnHuy = findViewById(R.id.btnHuy);
        btnLuuGD = findViewById(R.id.btnLuuGD);
    }

    void xuLyLuu() {
        String tenKhoan = edtTenKhoan.getText().toString().trim();
        String soTienStr = edtSoTien.getText().toString().trim();
        String ngayGD = edtNgayGD.getText().toString().trim();

        if (tenKhoan.isEmpty() || soTienStr.isEmpty() || ngayGD.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        long soTien = Long.parseLong(soTienStr);
        if (soTien <= 0) {
            Toast.makeText(this, "Số tiền phải lớn hơn 0", Toast.LENGTH_SHORT).show();
            return;
        }

        String loaiGD = rbThu.isChecked() ? "Thu" : "Chi";

        Intent data = new Intent();
        data.putExtra("tenKhoan", tenKhoan);
        data.putExtra("soTien", soTien);
        data.putExtra("loaiGD", loaiGD);
        data.putExtra("ngayGD", ngayGD);
        setResult(RESULT_OK, data);
        finish();
    }
}