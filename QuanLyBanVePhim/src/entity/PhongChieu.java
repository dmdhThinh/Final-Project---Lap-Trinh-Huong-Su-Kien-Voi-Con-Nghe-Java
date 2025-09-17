package entity;

public class PhongChieu {
    private int maPhongChieu;
    private String tenPhong;
    private int sucChua;

    public PhongChieu(int maPhongChieu, String tenPhong, int sucChua) {
        this.maPhongChieu = maPhongChieu;
        this.tenPhong = tenPhong;
        this.sucChua = sucChua;
    }

	public int getMaPhongChieu() {
		return maPhongChieu;
	}

	public void setMaPhongChieu(int maPhongChieu) {
		this.maPhongChieu = maPhongChieu;
	}

	public String getTenPhong() {
		return tenPhong;
	}

	public void setTenPhong(String tenPhong) {
		this.tenPhong = tenPhong;
	}

	public int getSucChua() {
		return sucChua;
	}

	public void setSucChua(int sucChua) {
		this.sucChua = sucChua;
	}

    
}