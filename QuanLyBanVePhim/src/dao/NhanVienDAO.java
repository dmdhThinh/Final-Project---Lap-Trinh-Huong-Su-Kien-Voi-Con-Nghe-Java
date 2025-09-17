package dao;

import connect.ConnectDB;
import entity.NhanVien;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NhanVienDAO {

    // Thêm Nhân Viên
    public boolean themNhanVien(NhanVien nhanVien) {
        String sql = "INSERT INTO NhanVien (MaNhanVien, TenNhanVien, NgaySinh, GioiTinh, SoDienThoai, Email, DiaChi) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nhanVien.getMaNhanVien());
            ps.setString(2, nhanVien.getTenNhanVien());
            ps.setDate(3, new java.sql.Date(nhanVien.getNgaySinh().getTime()));
            ps.setString(4, nhanVien.getGioiTinh());
            ps.setString(5, nhanVien.getSoDienThoai());
            ps.setString(6, nhanVien.getEmail());
            ps.setString(7, nhanVien.getDiaChi());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Sửa Nhân Viên
    public boolean suaNhanVien(NhanVien nhanVien) {
        String sql = "UPDATE NhanVien SET TenNhanVien = ?, NgaySinh = ?, GioiTinh = ?, SoDienThoai = ?, Email = ?, DiaChi = ? WHERE MaNhanVien = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nhanVien.getTenNhanVien());
            ps.setDate(2, new java.sql.Date(nhanVien.getNgaySinh().getTime()));
            ps.setString(3, nhanVien.getGioiTinh());
            ps.setString(4, nhanVien.getSoDienThoai());
            ps.setString(5, nhanVien.getEmail());
            ps.setString(6, nhanVien.getDiaChi());
            ps.setInt(7, nhanVien.getMaNhanVien());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Xóa Nhân Viên
    public boolean xoaNhanVien(int maNhanVien) {
        String sql = "DELETE FROM NhanVien WHERE MaNhanVien = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maNhanVien);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Lấy tất cả Nhân Viên
    public List<NhanVien> layTatCaNhanVien() {
        List<NhanVien> danhSachNhanVien = new ArrayList<>();
        String sql = "SELECT * FROM NhanVien";
        try (Connection conn = ConnectDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int maNhanVien = rs.getInt("MaNhanVien");
                String tenNhanVien = rs.getString("TenNhanVien");
                Date ngaySinh = rs.getDate("NgaySinh");
                String gioiTinh = rs.getString("GioiTinh");
                String soDienThoai = rs.getString("SoDienThoai");
                String email = rs.getString("Email");
                String diaChi = rs.getString("DiaChi");
                danhSachNhanVien.add(new NhanVien(maNhanVien, tenNhanVien, ngaySinh, gioiTinh, soDienThoai, email, diaChi));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return danhSachNhanVien;
    }

    // Lấy Nhân Viên theo Mã Nhân Viên
    public NhanVien layNhanVienTheoMa(int maNhanVien) {
        String sql = "SELECT * FROM NhanVien WHERE MaNhanVien = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maNhanVien);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String tenNhanVien = rs.getString("TenNhanVien");
                    Date ngaySinh = rs.getDate("NgaySinh");
                    String gioiTinh = rs.getString("GioiTinh");
                    String soDienThoai = rs.getString("SoDienThoai");
                    String email = rs.getString("Email");
                    String diaChi = rs.getString("DiaChi");
                    return new NhanVien(maNhanVien, tenNhanVien, ngaySinh, gioiTinh, soDienThoai, email, diaChi);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
