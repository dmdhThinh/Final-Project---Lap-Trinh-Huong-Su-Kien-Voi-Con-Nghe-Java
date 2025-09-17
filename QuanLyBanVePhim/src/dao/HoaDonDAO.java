package dao;

import connect.ConnectDB;
import entity.HoaDon;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HoaDonDAO {

    // Thêm Hóa Đơn
    public boolean themHoaDon(HoaDon hoaDon) {
        String sql = "INSERT INTO HoaDon (MaHoaDon, MaSuatChieu, MaGhe, NgayLap, MaNhanVien, MaKhachHang, TongTien, MaKhuyenMai) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, hoaDon.getMaHoaDon());
            ps.setInt(2, hoaDon.getMaSuatChieu());
            ps.setInt(3, hoaDon.getMaGhe());
            ps.setDate(4, Date.valueOf(hoaDon.getNgayLap()));
            ps.setInt(5, hoaDon.getMaNhanVien());
            ps.setInt(6, hoaDon.getMaKhachHang());
            ps.setDouble(7, hoaDon.getTongTien());
            ps.setObject(8, hoaDon.getMaKhuyenMai(), Types.INTEGER);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Sửa Hóa Đơn
    public boolean suaHoaDon(HoaDon hoaDon) {
        String sql = "UPDATE HoaDon SET MaSuatChieu = ?, MaGhe = ?, NgayLap = ?, MaNhanVien = ?, MaKhachHang = ?, TongTien = ?, MaKhuyenMai = ? WHERE MaHoaDon = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, hoaDon.getMaSuatChieu());
            ps.setInt(2, hoaDon.getMaGhe());
            ps.setDate(3, Date.valueOf(hoaDon.getNgayLap()));
            ps.setInt(4, hoaDon.getMaNhanVien());
            ps.setInt(5, hoaDon.getMaKhachHang());
            ps.setDouble(6, hoaDon.getTongTien());
            ps.setObject(7, hoaDon.getMaKhuyenMai(), Types.INTEGER);
            ps.setInt(8, hoaDon.getMaHoaDon());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Xóa Hóa Đơn
    public boolean xoaHoaDon(Connection conn, int maHoaDon) {
        String sql = "DELETE FROM HoaDon WHERE MaHoaDon = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maHoaDon);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }


    // Lấy tất cả Hóa Đơn
    public List<HoaDon> layTatCaHoaDon() {
        List<HoaDon> danhSachHoaDon = new ArrayList<>();
        String sql = "SELECT * FROM HoaDon";
        try (Connection conn = ConnectDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int maHoaDon = rs.getInt("MaHoaDon");
                int maSuatChieu = rs.getInt("MaSuatChieu");
                int maGhe = rs.getInt("MaGhe");
                LocalDate ngayLap = rs.getDate("NgayLap").toLocalDate();
                int maNhanVien = rs.getInt("MaNhanVien");
                int maKhachHang = rs.getInt("MaKhachHang");
                double tongTien = rs.getDouble("TongTien");
                Integer maKhuyenMai = (Integer) rs.getObject("MaKhuyenMai");
                danhSachHoaDon.add(new HoaDon(maHoaDon, maSuatChieu, maGhe, ngayLap, maNhanVien, maKhachHang, tongTien, maKhuyenMai));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return danhSachHoaDon;
    }

    // Lấy Hóa Đơn theo Mã Khách Hàng
    public List<HoaDon> layHoaDonTheoMaKhachHang(int maKhachHang) {
        List<HoaDon> danhSachHoaDon = new ArrayList<>();
        String sql = "SELECT * FROM HoaDon WHERE MaKhachHang = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maKhachHang);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int maHoaDon = rs.getInt("MaHoaDon");
                    int maSuatChieu = rs.getInt("MaSuatChieu");
                    int maGhe = rs.getInt("MaGhe");
                    LocalDate ngayLap = rs.getDate("NgayLap").toLocalDate();
                    int maNhanVien = rs.getInt("MaNhanVien");
                    double tongTien = rs.getDouble("TongTien");
                    Integer maKhuyenMai = (Integer) rs.getObject("MaKhuyenMai");
                    danhSachHoaDon.add(new HoaDon(maHoaDon, maSuatChieu, maGhe, ngayLap, maNhanVien, maKhachHang, tongTien, maKhuyenMai));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return danhSachHoaDon;
    }

    // Tìm kiếm Hóa Đơn theo từ khóa
    public List<HoaDon> timKiemHoaDon(String keyword) {
        List<HoaDon> danhSachHoaDon = new ArrayList<>();
        String sql = "SELECT * FROM HoaDon WHERE MaHoaDon LIKE ? OR NgayLap LIKE ? OR MaNhanVien LIKE ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ps.setString(3, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int maHoaDon = rs.getInt("MaHoaDon");
                    int maSuatChieu = rs.getInt("MaSuatChieu");
                    int maGhe = rs.getInt("MaGhe");
                    LocalDate ngayLap = rs.getDate("NgayLap").toLocalDate();
                    int maNhanVien = rs.getInt("MaNhanVien");
                    int maKhachHang = rs.getInt("MaKhachHang");
                    double tongTien = rs.getDouble("TongTien");
                    Integer maKhuyenMai = (Integer) rs.getObject("MaKhuyenMai");
                    danhSachHoaDon.add(new HoaDon(maHoaDon, maSuatChieu, maGhe, ngayLap, maNhanVien, maKhachHang, tongTien, maKhuyenMai));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return danhSachHoaDon;
    }

    // Tạo hóa đơn khi khách hàng mua vé
    public boolean taoHoaDon(HoaDon hoaDon) {
        String sql = "INSERT INTO HoaDon (MaHoaDon, MaSuatChieu, MaGhe, NgayLap, MaNhanVien, MaKhachHang, TongTien, MaKhuyenMai) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, hoaDon.getMaHoaDon());
            ps.setInt(2, hoaDon.getMaSuatChieu());
            ps.setInt(3, hoaDon.getMaGhe());
            ps.setDate(4, Date.valueOf(hoaDon.getNgayLap()));
            ps.setInt(5, hoaDon.getMaNhanVien());
            ps.setInt(6, hoaDon.getMaKhachHang());
            ps.setDouble(7, hoaDon.getTongTien());
            ps.setObject(8, hoaDon.getMaKhuyenMai(), Types.INTEGER);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
