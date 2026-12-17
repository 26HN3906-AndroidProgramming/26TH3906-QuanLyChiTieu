package com.example.quanlychitieu;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class GiaoDichAdapter extends RecyclerView.Adapter<GiaoDichAdapter.GiaoDichHolder> {

    Context context;
    ArrayList<GiaoDich> dsGiaoDich;

    public GiaoDichAdapter(Context context, ArrayList<GiaoDich> dsGiaoDich) {
        this.context = context;
        this.dsGiaoDich = dsGiaoDich;
    }

    @NonNull
    @Override
    public GiaoDichHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.item_giao_dich, parent, false);
        return new GiaoDichHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GiaoDichHolder holder, int position) {
        GiaoDich gd = dsGiaoDich.get(position);
        holder.tvTenKhoan.setText(gd.getTenKhoan());
        holder.tvNgayGD.setText(gd.getNgayGD());

        DecimalFormat dinhDangTien = new DecimalFormat("#,###");
        String tienChu = dinhDangTien.format(gd.getSoTien()) + " đ";

        if (gd.getLoaiGD().equals("Thu")) {
            holder.tvSoTienItem.setText("+ " + tienChu);
            holder.tvSoTienItem.setTextColor(Color.parseColor("#2E7D32"));
        } else {
            holder.tvSoTienItem.setText("- " + tienChu);
            holder.tvSoTienItem.setTextColor(Color.parseColor("#C62828"));
        }
    }

    @Override
    public int getItemCount() {
        return dsGiaoDich.size();
    }

    class GiaoDichHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView tvTenKhoan, tvNgayGD, tvSoTienItem;

        public GiaoDichHolder(@NonNull View itemView) {
            super(itemView);
            tvTenKhoan = itemView.findViewById(R.id.tvTenKhoan);
            tvNgayGD = itemView.findViewById(R.id.tvNgayGD);
            tvSoTienItem = itemView.findViewById(R.id.tvSoTienItem);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            int viTri = getAdapterPosition();
            if (viTri == RecyclerView.NO_POSITION) return;
            GiaoDich gdChon = dsGiaoDich.get(viTri);
            Toast.makeText(v.getContext(), gdChon.getTenKhoan() + " (" + gdChon.getLoaiGD() + ")", Toast.LENGTH_SHORT).show();
        }
    }
}