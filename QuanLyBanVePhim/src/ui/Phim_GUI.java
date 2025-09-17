package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import connect.ConnectDB;

public class Phim_GUI extends JFrame {
    private JPanel mainPanel;

    public Phim_GUI() {
        setTitle("Danh Sách Phim Đang Chiếu - Rạp Chiếu Phim");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Mở rộng màn hình full
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel menuPanel = new Menu_GUI(this);
        add(menuPanel, BorderLayout.NORTH);

        mainPanel = new JPanel();
        mainPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 20));

        loadPhimDangChieu();

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadPhimDangChieu() {
        String sql = "SELECT MaPhim, TenPhim FROM Phim WHERE TrangThai = 'Đang Chiếu'";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String maPhim = rs.getString("MaPhim");
                String tenPhim = rs.getString("TenPhim");

                JPanel phimPanel = new JPanel();
                phimPanel.setLayout(new BorderLayout());
                phimPanel.setPreferredSize(new Dimension(200, 200));
                phimPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                JLabel lblTenPhim = new JLabel(tenPhim, SwingConstants.CENTER);
                lblTenPhim.setFont(new Font("Arial", Font.BOLD, 16));

                JButton btnDatVe = new JButton("Đặt Vé");
                btnDatVe.addActionListener(e -> datVe(maPhim));

                phimPanel.add(lblTenPhim, BorderLayout.CENTER);
                phimPanel.add(btnDatVe, BorderLayout.SOUTH);

                mainPanel.add(phimPanel);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void datVe(String maPhim) {
        // Logic đặt vé cho phim đã chọn
        new BanVe_GUI(maPhim).setVisible(true);
        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Phim_GUI().setVisible(true);
        });
    }
}
