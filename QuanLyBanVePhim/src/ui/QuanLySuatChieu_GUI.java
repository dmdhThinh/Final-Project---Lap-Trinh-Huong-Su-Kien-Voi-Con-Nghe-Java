package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import connect.ConnectDB;
import com.toedter.calendar.JDateChooser;
import java.util.Date;

public class QuanLySuatChieu_GUI extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField tfTimKiem;

    public QuanLySuatChieu_GUI() {
        setTitle("Quản Lý Suất Chiếu - Rạp Chiếu Phim");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Mở rộng màn hình full
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // Tạo menu điều hướng từ Menu_GUI
        JPanel menuPanel = new Menu_GUI(this);
        mainPanel.add(menuPanel, BorderLayout.NORTH);

        // Tạo bảng danh sách suất chiếu
        String[] columnNames = {"Mã Suất Chiếu", "Mã Phim", "Mã Phòng Chiếu", "Giờ Bắt Đầu", "Giờ Kết Thúc"};
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        table.setRowHeight(30); // Tăng chiều cao hàng để dễ nhìn hơn
        table.setFont(new Font("Arial", Font.PLAIN, 16)); // Tăng kích thước font để dễ nhìn hơn
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(1200, 600)); // Tăng kích thước bảng

        // Khu vực tìm kiếm và các nút chức năng
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));

        tfTimKiem = new JTextField(20);
        controlPanel.add(new JLabel("Tìm Kiếm:"));
        controlPanel.add(tfTimKiem);

        JButton btnTimKiem = new JButton("Tìm Kiếm");
        btnTimKiem.addActionListener(e -> timKiemSuatChieu());
        controlPanel.add(btnTimKiem);

        JButton btnThemMoi = new JButton("Thêm Suất Chiếu");
        btnThemMoi.addActionListener(e -> themMoiSuatChieu());
        controlPanel.add(btnThemMoi);

        JButton btnChinhSua = new JButton("Chỉnh Sửa");
        btnChinhSua.addActionListener(e -> chinhSuaSuatChieu());
        controlPanel.add(btnChinhSua);

        JButton btnXoa = new JButton("Xóa");
        btnXoa.addActionListener(e -> xoaSuatChieu());
        controlPanel.add(btnXoa);

        mainPanel.add(controlPanel, BorderLayout.SOUTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        // Load danh sách suất chiếu khi khởi chạy
        lamMoiDanhSach();
    }

    private void themMoiSuatChieu() {
        JTextField tfMaSuatChieu = new JTextField();
        JComboBox<String> cbMaPhim = new JComboBox<>();
        JComboBox<String> cbMaPhongChieu = new JComboBox<>();
        JDateChooser dateChooserGioBatDau = new JDateChooser();
        dateChooserGioBatDau.setDateFormatString("yyyy-MM-dd HH:mm:ss");
        JTextField tfGioKetThuc = new JTextField();
        tfGioKetThuc.setEditable(false);

        // Load dữ liệu mã phim từ cơ sở dữ liệu vào JComboBox (chỉ phim đang chiếu)
        try (Connection conn = ConnectDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT MaPhim FROM Phim WHERE TrangThai = 'Đang Chiếu'")) {
            while (rs.next()) {
                String maPhim = rs.getString("MaPhim");
                cbMaPhim.addItem(maPhim);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Load dữ liệu mã phòng chiếu từ cơ sở dữ liệu vào JComboBox
        try (Connection conn = ConnectDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT MaPhongChieu FROM PhongChieu")) {
            while (rs.next()) {
                cbMaPhongChieu.addItem(rs.getString("MaPhongChieu"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Thêm sự kiện để cập nhật giờ kết thúc khi thay đổi mã phim hoặc giờ bắt đầu
        cbMaPhim.addActionListener(e -> updateGioKetThuc(cbMaPhim, dateChooserGioBatDau, tfGioKetThuc));
        dateChooserGioBatDau.getDateEditor().addPropertyChangeListener("date", evt -> updateGioKetThuc(cbMaPhim, dateChooserGioBatDau, tfGioKetThuc));

        Object[] message = {
            "Mã Suất Chiếu:", tfMaSuatChieu,
            "Mã Phim:", cbMaPhim,
            "Mã Phòng Chiếu:", cbMaPhongChieu,
            "Giờ Bắt Đầu:", dateChooserGioBatDau,
            "Giờ Kết Thúc:", tfGioKetThuc
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Thêm Suất Chiếu Mới", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String maSuatChieu = tfMaSuatChieu.getText().trim();
            String maPhim = (String) cbMaPhim.getSelectedItem();
            String maPhongChieu = (String) cbMaPhongChieu.getSelectedItem();
            String gioBatDau = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(dateChooserGioBatDau.getDate());
            String gioKetThuc = tfGioKetThuc.getText().trim();

            if (maSuatChieu.isEmpty() || maPhim.isEmpty() || maPhongChieu.isEmpty() || gioBatDau.isEmpty() || gioKetThuc.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                themMoiSuatChieu(); // Hiển thị lại dialog nếu có lỗi
                return;
            }

            // Kiểm tra ràng buộc không được thêm trùng mã phim vào mã phòng chiếu cùng ngày trong cùng 1 khung giờ
            try (Connection conn = ConnectDB.getConnection();
                 PreparedStatement ps = conn.prepareStatement("SELECT * FROM SuatChieu WHERE MaPhongChieu = ? AND ((GioBatDau <= ? AND GioKetThuc > ?) OR (GioBatDau < ? AND GioBatDau >= ?))")) {
                ps.setString(1, maPhongChieu);
                ps.setString(2, gioBatDau);
                ps.setString(3, gioBatDau);
                ps.setString(4, gioKetThuc);
                ps.setString(5, gioBatDau);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        JOptionPane.showMessageDialog(this, "Đã có suất chiếu khác trong cùng phòng chiếu và khung giờ.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                        themMoiSuatChieu(); // Hiển thị lại dialog nếu có lỗi
                        return;
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

            // Kiểm tra giờ bắt đầu phải lớn hơn giờ hiện tại
            Date now = new Date();
            if (dateChooserGioBatDau.getDate().before(now)) {
                JOptionPane.showMessageDialog(this, "Giờ bắt đầu phải lớn hơn giờ hiện tại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                themMoiSuatChieu(); // Hiển thị lại dialog nếu có lỗi
                return;
            }

            String sql = "INSERT INTO SuatChieu (MaSuatChieu, MaPhim, MaPhongChieu, GioBatDau, GioKetThuc) VALUES (?, ?, ?, ?, ?)";
            try (Connection conn = ConnectDB.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, maSuatChieu);
                ps.setString(2, maPhim);
                ps.setString(3, maPhongChieu);
                ps.setString(4, gioBatDau);
                ps.setString(5, gioKetThuc);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Thêm suất chiếu mới thành công.", "Thông Báo", JOptionPane.INFORMATION_MESSAGE);
                lamMoiDanhSach();
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Lỗi khi thêm suất chiếu mới.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                themMoiSuatChieu(); // Hiển thị lại dialog nếu có lỗi
            }
        }
    }

    private void updateGioKetThuc(JComboBox<String> cbMaPhim, JDateChooser dateChooserGioBatDau, JTextField tfGioKetThuc) {
        String selectedMaPhim = (String) cbMaPhim.getSelectedItem();
        if (selectedMaPhim != null) {
            try (Connection conn = ConnectDB.getConnection();
                 PreparedStatement ps = conn.prepareStatement("SELECT ThoiLuong FROM Phim WHERE MaPhim = ?")) {
                ps.setString(1, selectedMaPhim);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        int thoiLuong = rs.getInt("ThoiLuong");
                        Date gioBatDau = dateChooserGioBatDau.getDate();
                        if (gioBatDau != null) {
                            long gioKetThucMillis = gioBatDau.getTime() + thoiLuong * 60000;
                            tfGioKetThuc.setText(new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date(gioKetThucMillis)));
                        }
                    }
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void chinhSuaSuatChieu() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn suất chiếu cần chỉnh sửa.", "Thông Báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String maSuatChieu = (String) tableModel.getValueAt(selectedRow, 0);
        JComboBox<String> cbMaPhim = new JComboBox<>();
        JComboBox<String> cbMaPhongChieu = new JComboBox<>();
        JDateChooser dateChooserGioBatDau = new JDateChooser();
        dateChooserGioBatDau.setDateFormatString("yyyy-MM-dd HH:mm:ss");
        JTextField tfGioKetThuc = new JTextField();
        tfGioKetThuc.setEditable(false);

        // Load dữ liệu mã phim từ cơ sở dữ liệu vào JComboBox
        try (Connection conn = ConnectDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT MaPhim FROM Phim WHERE TrangThai = 'Đang Chiếu'")) {
            while (rs.next()) {
                String maPhim = rs.getString("MaPhim");
                cbMaPhim.addItem(maPhim);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Load dữ liệu mã phòng chiếu từ cơ sở dữ liệu vào JComboBox
        try (Connection conn = ConnectDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT MaPhongChieu FROM PhongChieu")) {
            while (rs.next()) {
                cbMaPhongChieu.addItem(rs.getString("MaPhongChieu"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Load thông tin suất chiếu hiện tại
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM SuatChieu WHERE MaSuatChieu = ?")) {
            ps.setString(1, maSuatChieu);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    cbMaPhim.setSelectedItem(rs.getString("MaPhim"));
                    cbMaPhongChieu.setSelectedItem(rs.getString("MaPhongChieu"));
                    dateChooserGioBatDau.setDate(rs.getTimestamp("GioBatDau"));
                    tfGioKetThuc.setText(rs.getString("GioKetThuc"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Thêm sự kiện để cập nhật giờ kết thúc khi thay đổi mã phim hoặc giờ bắt đầu
        cbMaPhim.addActionListener(e -> updateGioKetThuc(cbMaPhim, dateChooserGioBatDau, tfGioKetThuc));
        dateChooserGioBatDau.getDateEditor().addPropertyChangeListener("date", evt -> updateGioKetThuc(cbMaPhim, dateChooserGioBatDau, tfGioKetThuc));

        Object[] message = {
            "Mã Suất Chiếu:", maSuatChieu,
            "Mã Phim:", cbMaPhim,
            "Mã Phòng Chiếu:", cbMaPhongChieu,
            "Giờ Bắt Đầu:", dateChooserGioBatDau,
            "Giờ Kết Thúc:", tfGioKetThuc
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Chỉnh Sửa Suất Chiếu", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String maPhim = (String) cbMaPhim.getSelectedItem();
            String maPhongChieu = (String) cbMaPhongChieu.getSelectedItem();
            String gioBatDau = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(dateChooserGioBatDau.getDate());
            String gioKetThuc = tfGioKetThuc.getText().trim();

            if (maPhim.isEmpty() || maPhongChieu.isEmpty() || gioBatDau.isEmpty() || gioKetThuc.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                chinhSuaSuatChieu(); // Hiển thị lại dialog nếu có lỗi
                return;
            }

            String sql = "UPDATE SuatChieu SET MaPhim = ?, MaPhongChieu = ?, GioBatDau = ?, GioKetThuc = ? WHERE MaSuatChieu = ?";
            try (Connection conn = ConnectDB.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, maPhim);
                ps.setString(2, maPhongChieu);
                ps.setString(3, gioBatDau);
                ps.setString(4, gioKetThuc);
                ps.setString(5, maSuatChieu);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Chỉnh sửa suất chiếu thành công.", "Thông Báo", JOptionPane.INFORMATION_MESSAGE);
                lamMoiDanhSach();
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Lỗi khi chỉnh sửa suất chiếu.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                chinhSuaSuatChieu(); // Hiển thị lại dialog nếu có lỗi
            }
        }
    }

    private void xoaSuatChieu() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn suất chiếu cần xóa.", "Thông Báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String maSuatChieu = (String) tableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa suất chiếu này?", "Xác Nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String sql = "DELETE FROM SuatChieu WHERE MaSuatChieu = ?";
            try (Connection conn = ConnectDB.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, maSuatChieu);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Xóa suất chiếu thành công.", "Thông Báo", JOptionPane.INFORMATION_MESSAGE);
                lamMoiDanhSach();
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Lỗi khi xóa suất chiếu.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void lamMoiDanhSach() {
        tableModel.setRowCount(0); // Xóa dữ liệu cũ
        String sql = "SELECT * FROM SuatChieu";
        try (Connection conn = ConnectDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String maSuatChieu = rs.getString("MaSuatChieu");
                String maPhim = rs.getString("MaPhim");
                String maPhongChieu = rs.getString("MaPhongChieu");
                String gioBatDau = rs.getString("GioBatDau");
                String gioKetThuc = rs.getString("GioKetThuc");
                tableModel.addRow(new Object[]{maSuatChieu, maPhim, maPhongChieu, gioBatDau, gioKetThuc});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void timKiemSuatChieu() {
        String timKiem = tfTimKiem.getText().trim();
        if (timKiem.isEmpty()) {
            lamMoiDanhSach();
            return;
        }

        tableModel.setRowCount(0); // Xóa dữ liệu cũ
        String sql = "SELECT * FROM SuatChieu WHERE MaSuatChieu LIKE ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + timKiem + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String maSuatChieu = rs.getString("MaSuatChieu");
                    String maPhim = rs.getString("MaPhim");
                    String maPhongChieu = rs.getString("MaPhongChieu");
                    String gioBatDau = rs.getString("GioBatDau");
                    String gioKetThuc = rs.getString("GioKetThuc");
                    tableModel.addRow(new Object[]{maSuatChieu, maPhim, maPhongChieu, gioBatDau, gioKetThuc});
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new QuanLySuatChieu_GUI().setVisible(true);
        });
    }
}
