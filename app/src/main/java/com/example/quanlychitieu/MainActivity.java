package com.example.quanlychitieu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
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
    ActivityResultLauncher<Intent> moManHinhThem;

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

        moManHinhThem = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Intent data = result.getData();
                        String ten = data.getStringExtra("tenKhoan");
                        long tien = data.getLongExtra("soTien", 0);
                        String loai = data.getStringExtra("loaiGD");
                        String ngay = data.getStringExtra("ngayGD");

                        int maMoi = dsGiaoDich.size() + 1;
                        dsGiaoDich.add(0, new GiaoDich(maMoi, ten, tien, loai, ngay));
                        adapter.notifyItemInserted(0);
                        rvChiTieu.scrollToPosition(0);
                        capNhatTongTien();
                    }
                }
        );

        btnThemMoi.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ThemGiaoDichActivity.class);
            moManHinhThem.launch(intent);
        });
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