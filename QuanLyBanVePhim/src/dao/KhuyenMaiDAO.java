package dao;

import connect.ConnectDB;
import entity.KhuyenMai;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class KhuyenMaiDAO {

    // Thêm Khuyến Mãi
    public boolean themKhuyenMai(KhuyenMai khuyenMai) {
        String sql = "INSERT INTO KhuyenMai (MaKhuyenMai, MoTa, PhanTramGiam) VALUES (?, ?, ?)";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, khuyenMai.getMaKhuyenMai());
            ps.setString(2, khuyenMai.getMoTa());
            ps.setDouble(3, khuyenMai.getPhanTramGiam());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Kiểm tra Mã Khuyến Mãi đã tồn tại
    public boolean kiemTraMaKhuyenMai(int maKhuyenMai) {
        String sql = "SELECT COUNT(*) FROM KhuyenMai WHERE MaKhuyenMai = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maKhuyenMai);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Lấy tất cả Khuyến Mãi
    public List<KhuyenMai> layTatCaKhuyenMai() {
        List<KhuyenMai> danhSachKhuyenMai = new ArrayList<>();
        String sql = "SELECT * FROM KhuyenMai";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int maKhuyenMai = rs.getInt("MaKhuyenMai");
                String moTa = rs.getString("MoTa");
                double phanTramGiam = rs.getDouble("PhanTramGiam");
                danhSachKhuyenMai.add(new KhuyenMai(maKhuyenMai, moTa, phanTramGiam));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return danhSachKhuyenMai;
    }
}
