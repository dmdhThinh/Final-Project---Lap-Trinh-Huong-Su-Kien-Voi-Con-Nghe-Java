package dao;

import connect.ConnectDB;
import entity.Ghe;
import entity.HoaDon;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GheDAO {

    // Lấy tất cả Ghế
    public List<Ghe> layTatCaGhe() {
        List<Ghe> danhSachGhe = new ArrayList<>();
        String sql = "SELECT * FROM Ghe";
        try (Connection conn = ConnectDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int maGhe = rs.getInt("MaGhe");
                int maPhongChieu = rs.getInt("MaPhongChieu");
                String trangThai = rs.getString("TrangThai");
                danhSachGhe.add(new Ghe(maGhe, maPhongChieu, trangThai));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return danhSachGhe;
    }

    // Lấy Ghế theo Mã Phòng Chiếu
    public List<Ghe> layGheTheoMaPhongChieu(int maPhongChieu) {
        List<Ghe> danhSachGhe = new ArrayList<>();
        String sql = "SELECT * FROM Ghe WHERE MaPhongChieu = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maPhongChieu);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int maGhe = rs.getInt("MaGhe");
                    String trangThai = rs.getString("TrangThai");
                    danhSachGhe.add(new Ghe(maGhe, maPhongChieu, trangThai));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return danhSachGhe;
    }

    // Lấy Ghế theo Mã Suất Chiếu
    public List<Ghe> layGheTheoMaSuatChieu(String maSuatChieu) {
        List<Ghe> danhSachGhe = new ArrayList<>();
        String sql = "SELECT MaGhe, TrangThai FROM Ghe WHERE MaPhongChieu IN (SELECT MaPhongChieu FROM SuatChieu WHERE MaSuatChieu = ?)";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSuatChieu);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int maGhe = rs.getInt("MaGhe");
                    String trangThai = rs.getString("TrangThai");
                    danhSachGhe.add(new Ghe(maGhe, 0, trangThai));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return danhSachGhe;
    }

    // Cập nhật trạng thái Ghế sau khi đặt
    public boolean capNhatTrangThaiGheSauKhiDat(int maGhe, String trangThai) {
        String sql = "UPDATE Ghe SET TrangThai = ? WHERE MaGhe = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, trangThai);
            ps.setInt(2, maGhe);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Cập nhật trạng thái Ghế sau khi xóa Hóa Đơn
    public boolean capNhatTrangThaiGheSauKhiXoaHoaDon(Connection conn, int maHoaDon) {
        String sql = "UPDATE Ghe SET TrangThai = 'Trống' WHERE MaGhe IN (SELECT MaGhe FROM HoaDon WHERE MaHoaDon = ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maHoaDon);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }


}

