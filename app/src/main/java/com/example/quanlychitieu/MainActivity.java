package com.example.quanlychitieu;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    TextView tvSoDu, tvTongThu, tvTongChi;
    RecyclerView rvChiTieu;
    Button btnThemMoi;

    ArrayList<GiaoDich> dsGiaoDich;
    GiaoDichAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TimDieuKhien();
        taoDuLieuMau();

        rvChiTieu.setLayoutManager(new LinearLayoutManager(this));
        adapter = new GiaoDichAdapter(this, dsGiaoDich);
        rvChiTieu.setAdapter(adapter);

        capNhatTongTien();

        btnThemMoi.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Chức năng thêm đang phát triển", Toast.LENGTH_SHORT).show()
        );
    }

    void TimDieuKhien() {
        tvSoDu = findViewById(R.id.tvSoDu);
        tvTongThu = findViewById(R.id.tvTongThu);
        tvTongChi = findViewById(R.id.tvTongChi);
        rvChiTieu = findViewById(R.id.rvChiTieu);
        btnThemMoi = findViewById(R.id.btnThemMoi);
    }

    void taoDuLieuMau() {
        dsGiaoDich = new ArrayList<>();
        dsGiaoDich.add(new GiaoDich(1, "Tiền trợ cấp tháng 12", 3000000, "Thu", "15/12/2026"));
        dsGiaoDich.add(new GiaoDich(2, "Ăn trưa cơm tấm", 40000, "Chi", "16/12/2026"));
        dsGiaoDich.add(new GiaoDich(3, "Đổ xăng xe máy", 70000, "Chi", "16/12/2026"));
        dsGiaoDich.add(new GiaoDich(4, "Mua sách giáo trình", 120000, "Chi", "17/12/2026"));
    }

    void capNhatTongTien() {
        long tongThu = 0;
        long tongChi = 0;

        for (GiaoDich gd : dsGiaoDich) {
            if (gd.getLoaiGD().equals("Thu")) {
                tongThu += gd.getSoTien();
            } else {
                tongChi += gd.getSoTien();
            }
        }

        long soDu = tongThu - tongChi;
        DecimalFormat dinhDangTien = new DecimalFormat("#,###");

        tvTongThu.setText("Tổng thu: " + dinhDangTien.format(tongThu) + " đ");
        tvTongChi.setText("Tổng chi: " + dinhDangTien.format(tongChi) + " đ");
        tvSoDu.setText(dinhDangTien.format(soDu) + " đ");
    }
}