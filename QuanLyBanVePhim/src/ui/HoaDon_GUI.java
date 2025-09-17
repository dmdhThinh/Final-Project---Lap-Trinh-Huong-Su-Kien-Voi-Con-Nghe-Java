package ui;

import dao.GheDAO;
import dao.HoaDonDAO;
import entity.HoaDon;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import connect.ConnectDB;

import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import java.sql.Connection;
import java.sql.SQLException;

public class HoaDon_GUI extends JFrame {
    private JTable tableHoaDon;
    private JTextField tfTimKiem;
    private HoaDonDAO hoaDonDAO;
    private GheDAO gheDAO;

    public HoaDon_GUI() {
        hoaDonDAO = new HoaDonDAO();
        gheDAO = new GheDAO();

        setTitle("Quản Lý Hóa Đơn - Rạp Chiếu Phim");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Mở rộng màn hình full
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // Gọi menu từ Menu_GUI
        setupMenu(mainPanel);
        setupInvoiceTable(mainPanel);
        setupControlPanel(mainPanel);

        add(mainPanel);

        // Load danh sách hóa đơn khi khởi chạy
        lamMoiDanhSach();
    }

    private void setupMenu(JPanel mainPanel) {
        JPanel menuPanel = new Menu_GUI(this);
        mainPanel.add(menuPanel, BorderLayout.NORTH);
    }

    private void setupInvoiceTable(JPanel mainPanel) {
        String[] columnNames = {"Mã Hóa Đơn", "Mã Suất Chiếu", "Mã Ghế", "Ngày Lập", "Nhân Viên", "Khách Hàng", "Tổng Tiền", "Khuyến Mãi"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        tableHoaDon = new JTable(tableModel);
        tableHoaDon.setRowHeight(30);
        tableHoaDon.setFont(new Font("Arial", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(tableHoaDon);
        scrollPane.setPreferredSize(new Dimension(1200, 600));
        mainPanel.add(scrollPane, BorderLayout.CENTER);
    }

    private void setupControlPanel(JPanel mainPanel) {
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        tfTimKiem = new JTextField(20);
        controlPanel.add(new JLabel("Tìm Kiếm:"));
        controlPanel.add(tfTimKiem);

        JButton btnTimKiem = new JButton("Tìm Kiếm");
        btnTimKiem.addActionListener(e -> timKiemHoaDon());
        controlPanel.add(btnTimKiem);

        JButton btnChinhSua = new JButton("Chỉnh Sửa");
        btnChinhSua.addActionListener(e -> chinhSuaHoaDon());
        controlPanel.add(btnChinhSua);

        JButton btnInLai = new JButton("In Lại");
        btnInLai.addActionListener(e -> inLaiHoaDon());
        controlPanel.add(btnInLai);

        JButton btnXoa = new JButton("Xóa");
        btnXoa.addActionListener(e -> xoaHoaDon());
        controlPanel.add(btnXoa);

        mainPanel.add(controlPanel, BorderLayout.SOUTH);
    }

    private void timKiemHoaDon() {
        String keyword = tfTimKiem.getText().trim();
        List<HoaDon> danhSachHoaDon = hoaDonDAO.timKiemHoaDon(keyword);
        capNhatBangHoaDon(danhSachHoaDon);
    }

    private void chinhSuaHoaDon() {
        int selectedRow = tableHoaDon.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn hóa đơn cần chỉnh sửa.", "Thông Báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String maHoaDon = tableHoaDon.getValueAt(selectedRow, 0).toString();
        // Thực hiện chỉnh sửa hóa đơn (có thể là một dialog khác hoặc một JFrame khác để nhập thông tin mới)
    }

    private void inLaiHoaDon() {
        int selectedRow = tableHoaDon.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn hóa đơn cần in lại.", "Thông Báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String maHoaDon = tableHoaDon.getValueAt(selectedRow, 0).toString();
        // Thực hiện in lại hóa đơn
    }

    private void xoaHoaDon() {
        int selectedRow = tableHoaDon.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn hóa đơn cần xóa.", "Thông Báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Object maHoaDonObj = tableHoaDon.getValueAt(selectedRow, 0);
        if (maHoaDonObj instanceof Integer) {
            int maHoaDon = (Integer) maHoaDonObj;
            try (Connection conn = ConnectDB.getConnection()) {
                conn.setAutoCommit(false);

                // Xóa hóa đơn
                boolean xoaHoaDonThanhCong = hoaDonDAO.xoaHoaDon(conn, maHoaDon);

                // Xóa hóa đơn
                if (xoaHoaDonThanhCong) {
                    conn.commit();
                    JOptionPane.showMessageDialog(this, "Xóa hóa đơn thành công.", "Thông Báo", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    conn.rollback();
                    JOptionPane.showMessageDialog(this, "Xóa hóa đơn thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Có lỗi xảy ra khi thực hiện giao dịch.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            lamMoiDanhSach();
        } else {
            JOptionPane.showMessageDialog(this, "Lỗi khi lấy mã hóa đơn từ bảng.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void lamMoiDanhSach() {
        List<HoaDon> danhSachHoaDon = hoaDonDAO.layTatCaHoaDon();
        capNhatBangHoaDon(danhSachHoaDon);
    }

    private void capNhatBangHoaDon(List<HoaDon> danhSachHoaDon) {
        DefaultTableModel model = (DefaultTableModel) tableHoaDon.getModel();
        model.setRowCount(0);
        for (HoaDon hoaDon : danhSachHoaDon) {
            model.addRow(new Object[]{
                    hoaDon.getMaHoaDon(),
                    hoaDon.getMaSuatChieu(),
                    hoaDon.getMaGhe(),
                    hoaDon.getNgayLap(),
                    hoaDon.getMaNhanVien(),
                    hoaDon.getMaKhachHang(),
                    hoaDon.getTongTien(),
                    hoaDon.getMaKhuyenMai() != null ? hoaDon.getMaKhuyenMai() : ""
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HoaDon_GUI().setVisible(true);
        });
    }
}
