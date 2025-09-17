package entity;

public class KhuyenMai {
    private int maKhuyenMai;
    private String moTa;
    private double phanTramGiam;

    public KhuyenMai(int maKhuyenMai, String moTa, double phanTramGiam) {
        this.maKhuyenMai = maKhuyenMai;
        this.moTa = moTa;
        this.phanTramGiam = phanTramGiam;
    }

	public int getMaKhuyenMai() {
		return maKhuyenMai;
	}

	public void setMaKhuyenMai(int maKhuyenMai) {
		this.maKhuyenMai = maKhuyenMai;
	}

	public String getMoTa() {
		return moTa;
	}

	public void setMoTa(String moTa) {
		this.moTa = moTa;
	}

	public double getPhanTramGiam() {
		return phanTramGiam;
	}

	public void setPhanTramGiam(double phanTramGiam) {
		this.phanTramGiam = phanTramGiam;
	}

}