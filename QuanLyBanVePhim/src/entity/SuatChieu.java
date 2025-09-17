package entity;

import java.time.LocalDate;

public class SuatChieu {
    private int maSuatChieu;
    private int maPhim;
    private int maPhongChieu;
    private LocalDate gioBatDau;
    private LocalDate gioKetThuc;

    public SuatChieu(int maSuatChieu, int maPhim, int maPhongChieu, LocalDate gioBatDau, LocalDate gioKetThuc) {
        this.maSuatChieu = maSuatChieu;
        this.maPhim = maPhim;
        this.maPhongChieu = maPhongChieu;
        this.gioBatDau = gioBatDau;
        this.gioKetThuc = gioKetThuc;
    }

	public int getMaSuatChieu() {
		return maSuatChieu;
	}

	public void setMaSuatChieu(int maSuatChieu) {
		this.maSuatChieu = maSuatChieu;
	}

	public int getMaPhim() {
		return maPhim;
	}

	public void setMaPhim(int maPhim) {
		this.maPhim = maPhim;
	}

	public int getMaPhongChieu() {
		return maPhongChieu;
	}

	public void setMaPhongChieu(int maPhongChieu) {
		this.maPhongChieu = maPhongChieu;
	}

	public LocalDate getGioBatDau() {
		return gioBatDau;
	}

	public void setGioBatDau(LocalDate gioBatDau) {
		this.gioBatDau = gioBatDau;
	}

	public LocalDate getGioKetThuc() {
		return gioKetThuc;
	}

	public void setGioKetThuc(LocalDate gioKetThuc) {
		this.gioKetThuc = gioKetThuc;
	}


}