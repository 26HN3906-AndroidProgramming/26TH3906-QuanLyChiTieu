package com.example.quanlychitieu;

public class GiaoDich {
    private int maGD;
    private String tenKhoan;
    private long soTien;
    private String loaiGD; // "Thu" hoặc "Chi"
    private String ngayGD;

    public GiaoDich(int maGD, String tenKhoan, long soTien, String loaiGD, String ngayGD) {
        this.maGD = maGD;
        this.tenKhoan = tenKhoan;
        this.soTien = soTien;
        this.loaiGD = loaiGD;
        this.ngayGD = ngayGD;
    }

    public int getMaGD() {
        return maGD;
    }

    public void setMaGD(int maGD) {
        this.maGD = maGD;
    }

    public String getTenKhoan() {
        return tenKhoan;
    }

    public void setTenKhoan(String tenKhoan) {
        this.tenKhoan = tenKhoan;
    }

    public long getSoTien() {
        return soTien;
    }

    public void setSoTien(long soTien) {
        this.soTien = soTien;
    }

    public String getLoaiGD() {
        return loaiGD;
    }

    public void setLoaiGD(String loaiGD) {
        this.loaiGD = loaiGD;
    }

    public String getNgayGD() {
        return ngayGD;
    }

    public void setNgayGD(String ngayGD) {
        this.ngayGD = ngayGD;
    }
}