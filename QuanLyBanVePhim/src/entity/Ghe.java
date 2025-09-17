package entity;

public class Ghe {
    private int maGhe;
    private int maPhongChieu;
    private String trangThai;

    public Ghe(int maGhe, int maPhongChieu, String trangThai) {
        this.maGhe = maGhe;
        this.maPhongChieu = maPhongChieu;
        this.trangThai = trangThai;
    }

    public int getMaGhe() {
        return maGhe;
    }

    public void setMaGhe(int maGhe) {
        this.maGhe = maGhe;
    }

    public int getMaPhongChieu() {
        return maPhongChieu;
    }

    public void setMaPhongChieu(int maPhongChieu) {
        this.maPhongChieu = maPhongChieu;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
}
