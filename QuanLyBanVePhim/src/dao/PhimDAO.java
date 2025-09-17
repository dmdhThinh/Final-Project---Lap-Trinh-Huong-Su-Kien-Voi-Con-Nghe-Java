package dao;

import connect.ConnectDB;
import entity.Phim;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PhimDAO {

    // Thêm Phim
    public boolean themPhim(Phim phim) {
        String sql = "INSERT INTO Phim (MaPhim, TenPhim, TheLoai, ThoiLuong, TrangThai) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, phim.getMaPhim());
            ps.setString(2, phim.getTenPhim());
            ps.setString(3, phim.getTheLoai());
            ps.setInt(4, phim.getThoiLuong());
            ps.setString(5, phim.getTrangThai());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Sửa Phim
    public boolean suaPhim(Phim phim) {
        String sql = "UPDATE Phim SET TenPhim = ?, TheLoai = ?, ThoiLuong = ?, TrangThai = ? WHERE MaPhim = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, phim.getTenPhim());
            ps.setString(2, phim.getTheLoai());
            ps.setInt(3, phim.getThoiLuong());
            ps.setString(4, phim.getTrangThai());
            ps.setInt(5, phim.getMaPhim());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Xóa Phim
    public boolean xoaPhim(int maPhim) {
        String sql = "DELETE FROM Phim WHERE MaPhim = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maPhim);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Lấy tất cả Phim
    public List<Phim> layTatCaPhim() {
        List<Phim> danhSachPhim = new ArrayList<>();
        String sql = "SELECT * FROM Phim";
        try (Connection conn = ConnectDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int maPhim = rs.getInt("MaPhim");
                String tenPhim = rs.getString("TenPhim");
                String theLoai = rs.getString("TheLoai");
                int thoiLuong = rs.getInt("ThoiLuong");
                String trangThai = rs.getString("TrangThai");
                danhSachPhim.add(new Phim(maPhim, tenPhim, theLoai, thoiLuong, trangThai));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return danhSachPhim;
    }

    // Tìm kiếm Phim theo từ khóa
    public List<Phim> timKiemPhim(String keyword) {
        List<Phim> danhSachPhim = new ArrayList<>();
        String sql = "SELECT * FROM Phim WHERE TenPhim LIKE ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int maPhim = rs.getInt("MaPhim");
                    String tenPhim = rs.getString("TenPhim");
                    String theLoai = rs.getString("TheLoai");
                    int thoiLuong = rs.getInt("ThoiLuong");
                    String trangThai = rs.getString("TrangThai");
                    danhSachPhim.add(new Phim(maPhim, tenPhim, theLoai, thoiLuong, trangThai));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return danhSachPhim;
    }
}
