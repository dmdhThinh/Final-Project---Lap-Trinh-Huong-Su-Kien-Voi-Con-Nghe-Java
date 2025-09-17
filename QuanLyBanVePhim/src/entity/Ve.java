package entity;

public class Ve {
    private int maVe;
    private int maSuatChieu;
    private int maGhe;
    private double giaTien;

    public Ve(int maVe, int maSuatChieu, int maGhe, double giaTien) {
        this.maVe = maVe;
        this.maSuatChieu = maSuatChieu;
        this.maGhe = maGhe;
        this.giaTien = giaTien;
    }

	public int getMaVe() {
		return maVe;
	}

	public void setMaVe(int maVe) {
		this.maVe = maVe;
	}

	public int getMaSuatChieu() {
		return maSuatChieu;
	}

	public void setMaSuatChieu(int maSuatChieu) {
		this.maSuatChieu = maSuatChieu;
	}

	public int getMaGhe() {
		return maGhe;
	}

	public void setMaGhe(int maGhe) {
		this.maGhe = maGhe;
	}

	public double getGiaTien() {
		return giaTien;
	}

	public void setGiaTien(double giaTien) {
		this.giaTien = giaTien;
	}

    
}