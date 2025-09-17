package dao;

import connect.ConnectDB;
import entity.SuatChieu;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SuatChieuDAO {

    // Thêm Suất Chiếu
    public boolean themSuatChieu(SuatChieu suatChieu) {
        String sql = "INSERT INTO SuatChieu (MaSuatChieu, MaPhim, MaPhongChieu, GioBatDau, GioKetThuc) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, suatChieu.getMaSuatChieu());
            ps.setInt(2, suatChieu.getMaPhim());
            ps.setInt(3, suatChieu.getMaPhongChieu());
            ps.setTimestamp(4, Timestamp.valueOf(suatChieu.getGioBatDau().atStartOfDay()));
            ps.setTimestamp(5, Timestamp.valueOf(suatChieu.getGioKetThuc().atStartOfDay()));
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Sửa Suất Chiếu
    public boolean suaSuatChieu(SuatChieu suatChieu) {
        String sql = "UPDATE SuatChieu SET MaPhim = ?, MaPhongChieu = ?, GioBatDau = ?, GioKetThuc = ? WHERE MaSuatChieu = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, suatChieu.getMaPhim());
            ps.setInt(2, suatChieu.getMaPhongChieu());
            ps.setTimestamp(3, Timestamp.valueOf(suatChieu.getGioBatDau().atStartOfDay()));
            ps.setTimestamp(4, Timestamp.valueOf(suatChieu.getGioKetThuc().atStartOfDay()));
            ps.setInt(5, suatChieu.getMaSuatChieu());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Xóa Suất Chiếu
    public boolean xoaSuatChieu(int maSuatChieu) {
        String sql = "DELETE FROM SuatChieu WHERE MaSuatChieu = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maSuatChieu);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Lấy tất cả Suất Chiếu
    public List<SuatChieu> layTatCaSuatChieu() {
        List<SuatChieu> danhSachSuatChieu = new ArrayList<>();
        String sql = "SELECT * FROM SuatChieu";
        try (Connection conn = ConnectDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int maSuatChieu = rs.getInt("MaSuatChieu");
                int maPhim = rs.getInt("MaPhim");
                int maPhongChieu = rs.getInt("MaPhongChieu");
                LocalDateTime gioBatDau = rs.getTimestamp("GioBatDau").toLocalDateTime();
                LocalDateTime gioKetThuc = rs.getTimestamp("GioKetThuc").toLocalDateTime();
                danhSachSuatChieu.add(new SuatChieu(maSuatChieu, maPhim, maPhongChieu, gioBatDau.toLocalDate(), gioKetThuc.toLocalDate()));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return danhSachSuatChieu;
    }

    // Lấy Suất Chiếu theo Mã Suất Chiếu
    public SuatChieu laySuatChieuTheoMa(int maSuatChieu) {
        String sql = "SELECT * FROM SuatChieu WHERE MaSuatChieu = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maSuatChieu);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int maPhim = rs.getInt("MaPhim");
                    int maPhongChieu = rs.getInt("MaPhongChieu");
                    LocalDateTime gioBatDau = rs.getTimestamp("GioBatDau").toLocalDateTime();
                    LocalDateTime gioKetThuc = rs.getTimestamp("GioKetThuc").toLocalDateTime();
                    return new SuatChieu(maSuatChieu, maPhim, maPhongChieu, gioBatDau.toLocalDate(), gioKetThuc.toLocalDate());
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
