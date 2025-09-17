package ui;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import connect.ConnectDB;
import dao.KhuyenMaiDAO;
import entity.KhuyenMai;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class BanVe_GUI extends JFrame {
    private JComboBox<String> cbPhim, cbPhongChieu, cbSuatChieu, cbNhanVien, cbKhachHang, cbKhuyenMai;
    private JPanel pnlSoDoGhe;
    private JTextArea txtThongTinHoaDon;
    private JButton btnInHoaDon, btnLuu, btnHuy, btnThemKhuyenMai;
    private int soGheDaChon = 0;
    private double tongTien = 0.0;

    private KhuyenMaiDAO khuyenMaiDAO;

    public BanVe_GUI(String maPhim) {
        setTitle("Bán Vé - Rạp Chiếu Phim");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Mở rộng màn hình full
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        khuyenMaiDAO = new KhuyenMaiDAO();

        setLayout(new BorderLayout());

        // Thêm menu từ Menu_GUI
        JPanel menuPanel = new Menu_GUI(this);
        add(menuPanel, BorderLayout.NORTH);

        // Panel chọn thông tin phim, phòng chiếu, suất chiếu, nhân viên, khách hàng, khuyến mãi
        JPanel pnlThongTin = new JPanel(new GridLayout(6, 2, 10, 10));
        pnlThongTin.setBorder(BorderFactory.createTitledBorder("Chọn Thông Tin"));

        cbPhim = new JComboBox<>();
        cbPhongChieu = new JComboBox<>();
        cbSuatChieu = new JComboBox<>();
        cbNhanVien = new JComboBox<>();
        cbKhachHang = new JComboBox<>();
        cbKhuyenMai = new JComboBox<>();

        pnlThongTin.add(new JLabel("Chọn Phim:"));
        pnlThongTin.add(cbPhim);
        pnlThongTin.add(new JLabel("Chọn Phòng Chiếu:"));
        pnlThongTin.add(cbPhongChieu);
        pnlThongTin.add(new JLabel("Chọn Suất Chiếu:"));
        pnlThongTin.add(cbSuatChieu);
        pnlThongTin.add(new JLabel("Chọn Nhân Viên:"));
        pnlThongTin.add(cbNhanVien);
        pnlThongTin.add(new JLabel("Chọn Khách Hàng:"));
        pnlThongTin.add(cbKhachHang);
        pnlThongTin.add(new JLabel("Chọn Khuyến Mãi:"));
        pnlThongTin.add(cbKhuyenMai);

        add(pnlThongTin, BorderLayout.WEST);

        // Panel sơ đồ ghế
        pnlSoDoGhe = new JPanel(new GridLayout(10, 10, 5, 5));
        pnlSoDoGhe.setBorder(BorderFactory.createTitledBorder("Sơ Đồ Phòng Chiếu"));
        add(pnlSoDoGhe, BorderLayout.CENTER);

        // Panel thông tin hóa đơn
        JPanel pnlHoaDon = new JPanel(new BorderLayout());
        pnlHoaDon.setBorder(BorderFactory.createTitledBorder("Thông Tin Hóa Đơn"));

        txtThongTinHoaDon = new JTextArea(10, 30);
        txtThongTinHoaDon.setEditable(false);
        pnlHoaDon.add(new JScrollPane(txtThongTinHoaDon), BorderLayout.CENTER);

        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnInHoaDon = new JButton("In Hóa Đơn");
        btnLuu = new JButton("Lưu");
        btnHuy = new JButton("Hủy");
        btnThemKhuyenMai = new JButton("Thêm Khuyến Mãi");

        pnlButtons.add(btnThemKhuyenMai);
        pnlButtons.add(btnInHoaDon);
        pnlButtons.add(btnLuu);
        pnlButtons.add(btnHuy);
        pnlHoaDon.add(pnlButtons, BorderLayout.SOUTH);

        add(pnlHoaDon, BorderLayout.EAST);

        // Load dữ liệu từ cơ sở dữ liệu
        loadDanhSachPhim();
        loadDanhSachNhanVien();
        loadDanhSachKhachHang();
        loadDanhSachKhuyenMai();

        // Thêm sự kiện
        cbPhim.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    loadDanhSachPhongChieu(e.getItem().toString().split(" - ")[0]);
                    updateThongTinHoaDon();
                }
            }
        });

        cbPhongChieu.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    loadDanhSachSuatChieu(e.getItem().toString().split(" - ")[0]);
                    updateThongTinHoaDon();
                }
            }
        });

        cbSuatChieu.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    loadSoDoGhe(e.getItem().toString().split(" - ")[0]);
                    updateThongTinHoaDon();
                }
            }
        });

        cbNhanVien.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    updateThongTinHoaDon();
                }
            }
        });

        cbKhachHang.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    updateThongTinHoaDon();
                }
            }
        });

        cbKhuyenMai.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    updateThongTinHoaDon();
                }
            }
        });

        btnHuy.addActionListener(e -> dispose());
        btnInHoaDon.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(BanVe_GUI.this, "Hóa đơn đã được in thành công!");
                inHoaDonPDF();
            }
        });

        btnThemKhuyenMai.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JPanel pnlForm = new JPanel(new GridLayout(3, 2, 10, 10));
                JTextField txtMaKhuyenMai = new JTextField();
                JTextField txtMoTa = new JTextField();
                JTextField txtPhanTramGiam = new JTextField();
                pnlForm.add(new JLabel("Mã Khuyến Mãi:"));
                pnlForm.add(txtMaKhuyenMai);
                pnlForm.add(new JLabel("Mô Tả Khuyến Mãi:"));
                pnlForm.add(txtMoTa);
                pnlForm.add(new JLabel("Phần Trăm Giảm (%):"));
                pnlForm.add(txtPhanTramGiam);

                int result = JOptionPane.showConfirmDialog(BanVe_GUI.this, pnlForm, "Thêm Khuyến Mãi", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                if (result == JOptionPane.OK_OPTION) {
                    try {
                        int maKhuyenMai = Integer.parseInt(txtMaKhuyenMai.getText().trim());
                        String moTa = txtMoTa.getText().trim();
                        double phanTramGiam = Double.parseDouble(txtPhanTramGiam.getText().trim());

                        if (!moTa.isEmpty() && phanTramGiam >= 0) {
                            if (khuyenMaiDAO.kiemTraMaKhuyenMai(maKhuyenMai)) {
                                JOptionPane.showMessageDialog(BanVe_GUI.this, "Mã khuyến mãi đã tồn tại, vui lòng nhập mã khác.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                            } else {
                                khuyenMaiDAO.themKhuyenMai(new KhuyenMai(maKhuyenMai, moTa, phanTramGiam));
                                loadDanhSachKhuyenMai();
                                JOptionPane.showMessageDialog(BanVe_GUI.this, "Thêm khuyến mãi thành công!");
                            }
                        } else {
                            JOptionPane.showMessageDialog(BanVe_GUI.this, "Vui lòng nhập đầy đủ thông tin và phần trăm giảm phải lớn hơn hoặc bằng 0.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(BanVe_GUI.this, "Mã khuyến mãi và phần trăm giảm phải là số.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        btnLuu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Lưu hóa đơn vào bảng HoaDon
                String maSuatChieu = (cbSuatChieu.getSelectedItem() != null) ? cbSuatChieu.getSelectedItem().toString().split(" - ")[0] : "";
                String maNhanVien = (cbNhanVien.getSelectedItem() != null) ? cbNhanVien.getSelectedItem().toString().split(" - ")[0] : "";
                String maKhachHang = (cbKhachHang.getSelectedItem() != null) ? cbKhachHang.getSelectedItem().toString().split(" - ")[0] : "";
                int maKhuyenMai = (cbKhuyenMai.getSelectedItem() != null) ? Integer.parseInt(cbKhuyenMai.getSelectedItem().toString().split(" - ")[0]) : 0;
                LocalDate ngayLap = LocalDate.now();

                // Lưu hóa đơn cho mỗi ghế đã chọn
                for (Component comp : pnlSoDoGhe.getComponents()) {
                    if (comp instanceof JButton) {
                        JButton btnGhe = (JButton) comp;
                        if (btnGhe.getBackground() == Color.YELLOW) {
                            String maGhe = btnGhe.getText();
                            String sqlInsertHoaDon = "INSERT INTO HoaDon (MaSuatChieu, MaGhe, NgayLap, MaNhanVien, MaKhachHang, TongTien, MaKhuyenMai) VALUES (?, ?, ?, ?, ?, ?, ?)";
                            try (Connection conn = ConnectDB.getConnection();
                                 PreparedStatement ps = conn.prepareStatement(sqlInsertHoaDon)) {
                                ps.setString(1, maSuatChieu);
                                ps.setString(2, maGhe);
                                ps.setDate(3, java.sql.Date.valueOf(ngayLap));
                                ps.setString(4, maNhanVien);
                                ps.setString(5, maKhachHang);
                                ps.setDouble(6, tongTien / soGheDaChon); // Tổng tiền chia cho số ghế đã chọn
                                ps.setInt(7, maKhuyenMai);
                                ps.executeUpdate();
                            } catch (SQLException ex) {
                                ex.printStackTrace();
                            }
                        }
                    }
                }

                JOptionPane.showMessageDialog(BanVe_GUI.this, "Lưu hóa đơn thành công!");

                // Thay đổi trạng thái ghế từ trống sang đã đặt
                for (Component comp : pnlSoDoGhe.getComponents()) {
                    if (comp instanceof JButton) {
                        JButton btnGhe = (JButton) comp;
                        if (btnGhe.getBackground() == Color.YELLOW) {
                            String maGhe = btnGhe.getText();
                            String sql = "UPDATE Ghe SET TrangThai = 'Đã đặt' WHERE MaGhe = ? AND MaPhongChieu IN (SELECT MaPhongChieu FROM SuatChieu WHERE MaSuatChieu = ?)";
                            try (Connection conn = ConnectDB.getConnection();
                                 PreparedStatement ps = conn.prepareStatement(sql)) {
                                ps.setString(1, maGhe);
                                ps.setString(2, maSuatChieu);
                                ps.executeUpdate();
                            } catch (SQLException ex) {
                                ex.printStackTrace();
                            }
                        }
                    }
                }
                loadSoDoGhe(maSuatChieu); // Cập nhật lại sơ đồ ghế
            }
        });

        setVisible(true);
    }

    private void loadDanhSachPhim() {
        String sql = "SELECT MaPhim, TenPhim FROM Phim WHERE TrangThai = 'Đang Chiếu'";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String maPhim = rs.getString("MaPhim");
                String tenPhim = rs.getString("TenPhim");
                cbPhim.addItem(maPhim + " - " + tenPhim);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadDanhSachPhongChieu(String maPhim) {
        cbPhongChieu.removeAllItems();
        String sql = "SELECT DISTINCT MaPhongChieu FROM SuatChieu WHERE MaPhim = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhim);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String maPhongChieu = rs.getString("MaPhongChieu");
                    cbPhongChieu.addItem(maPhongChieu);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadDanhSachSuatChieu(String maPhongChieu) {
        cbSuatChieu.removeAllItems();
        String sql = "SELECT MaSuatChieu, GioBatDau, GioKetThuc FROM SuatChieu WHERE MaPhongChieu = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhongChieu);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String maSuatChieu = rs.getString("MaSuatChieu");
                    String gioBatDau = rs.getString("GioBatDau");
                    String gioKetThuc = rs.getString("GioKetThuc");
                    cbSuatChieu.addItem(maSuatChieu + " - " + gioBatDau + " - " + gioKetThuc);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadDanhSachNhanVien() {
        String sql = "SELECT MaNhanVien, TenNhanVien FROM NhanVien";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String maNhanVien = rs.getString("MaNhanVien");
                String tenNhanVien = rs.getString("TenNhanVien");
                cbNhanVien.addItem(maNhanVien + " - " + tenNhanVien);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadDanhSachKhachHang() {
        String sql = "SELECT MaKhachHang, TenKhachHang FROM KhachHang";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String maKhachHang = rs.getString("MaKhachHang");
                String tenKhachHang = rs.getString("TenKhachHang");
                cbKhachHang.addItem(maKhachHang + " - " + tenKhachHang);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadDanhSachKhuyenMai() {
        cbKhuyenMai.removeAllItems();
        for (KhuyenMai khuyenMai : khuyenMaiDAO.layTatCaKhuyenMai()) {
            cbKhuyenMai.addItem(khuyenMai.getMaKhuyenMai() + " - " + khuyenMai.getMoTa() + " - " + khuyenMai.getPhanTramGiam() + "%");
        }
    }

    private void loadSoDoGhe(String maSuatChieu) {
        pnlSoDoGhe.removeAll();
        String sql = "SELECT MaGhe, TrangThai FROM Ghe WHERE MaPhongChieu IN (SELECT MaPhongChieu FROM SuatChieu WHERE MaSuatChieu = ?)";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSuatChieu);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String maGhe = rs.getString("MaGhe");
                    String trangThai = rs.getString("TrangThai");

                    JButton btnGhe = new JButton(maGhe);
                    if ("Đã đặt".equals(trangThai)) {
                        btnGhe.setBackground(Color.RED);
                        btnGhe.setEnabled(false);
                    } else {
                        btnGhe.setBackground(Color.GREEN);
                        btnGhe.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if (btnGhe.getBackground() == Color.GREEN) {
                                    btnGhe.setBackground(Color.YELLOW);
                                    soGheDaChon++;
                                } else if (btnGhe.getBackground() == Color.YELLOW) {
                                    btnGhe.setBackground(Color.GREEN);
                                    soGheDaChon--;
                                }
                                updateThongTinHoaDon();
                            }
                        });
                    }

                    pnlSoDoGhe.add(btnGhe);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        pnlSoDoGhe.revalidate();
        pnlSoDoGhe.repaint();
    }

    private void updateThongTinHoaDon() {
        StringBuilder sb = new StringBuilder();
        sb.append("Thông Tin Hóa Đơn:\n");

        if (cbSuatChieu.getSelectedItem() != null) {
            sb.append("Mã Suất Chiếu: ").append(cbSuatChieu.getSelectedItem().toString()).append("\n");
        }

        // Thêm mã ghế vào thông tin hóa đơn
        StringBuilder danhSachGhe = new StringBuilder();
        for (Component comp : pnlSoDoGhe.getComponents()) {
            if (comp instanceof JButton) {
                JButton btnGhe = (JButton) comp;
                if (btnGhe.getBackground() == Color.YELLOW) {
                    if (danhSachGhe.length() > 0) {
                        danhSachGhe.append(", ");
                    }
                    danhSachGhe.append(btnGhe.getText());
                }
            }
        }
        if (danhSachGhe.length() > 0) {
            sb.append("Mã Ghế: ").append(danhSachGhe.toString()).append("\n");
        }

        sb.append("Ngày Lập: ").append(LocalDate.now()).append("\n");

        if (cbNhanVien.getSelectedItem() != null) {
            sb.append("Mã Nhân Viên: ").append(cbNhanVien.getSelectedItem().toString()).append("\n");
        }
        if (cbKhachHang.getSelectedItem() != null) {
            sb.append("Mã Khách Hàng: ").append(cbKhachHang.getSelectedItem().toString()).append("\n");
        }
        if (cbKhuyenMai.getSelectedItem() != null) {
            String selectedKhuyenMai = cbKhuyenMai.getSelectedItem().toString();
            sb.append("Mã Khuyến Mãi: ").append(selectedKhuyenMai).append("\n");
            String[] khuyenMaiParts = selectedKhuyenMai.split(" - ");
            if (khuyenMaiParts.length > 2) {
                try {
                    double phanTramGiam = Double.parseDouble(khuyenMaiParts[2].replace("%", ""));
                    tongTien = (soGheDaChon * 100000) * (1 - phanTramGiam / 100);
                } catch (NumberFormatException ex) {
                    ex.printStackTrace();
                }
            }
        } else {
            tongTien = soGheDaChon * 100000;
        }

        if (tongTien < 0) {
            tongTien = 0;
        }
        sb.append("Tổng Tiền: ").append(String.format("%,.0f VNĐ", tongTien)).append("\n");

        txtThongTinHoaDon.setText(sb.toString());
    }

    private void inHoaDonPDF() {
        Document document = new Document(PageSize.A4);
        try {
            int count = 0;
            String fileName;
            do {
                fileName = String.format("HoaDon/HoaDon%s.pdf", count == 0 ? "" : String.format("_%02d", count));
                count++;
            } while (new java.io.File(fileName).exists());
            PdfWriter.getInstance(document, new FileOutputStream(fileName));
            document.open();

            Font fontTitle = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
            Font fontContent = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL);

            Paragraph title = new Paragraph("HÓA ĐƠN BÁN VÉ RẠP CHIẾU PHIM", fontTitle);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(new Paragraph("\n"));

            String[] lines = txtThongTinHoaDon.getText().split("\n");
            for (String line : lines) {
                document.add(new Paragraph(line, fontContent));
            }

            document.close();

            JOptionPane.showMessageDialog(this, "Hóa đơn đã được in ra file PDF thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (DocumentException | FileNotFoundException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Không thể in hóa đơn ra file PDF.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BanVe_GUI("1").setVisible(true));
    }
}
