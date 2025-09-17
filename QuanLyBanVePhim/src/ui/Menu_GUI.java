package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Menu_GUI extends JPanel {
    
    public Menu_GUI(JFrame currentFrame) {
        setLayout(new GridLayout(1, 7, 10, 10));
        String[] buttons = {"Phim", "Hóa Đơn", "Quản lý Phim", "Quản lý Suất Chiếu", "Quản lý Khách Hàng", "Quản lý Nhân Viên", "Thống Kê"};
        
        for (String btnText : buttons) {
            JButton button = new JButton(btnText);
            button.setFocusPainted(false);
            button.setFont(new Font("Arial", Font.BOLD, 14));
            button.setBackground(new Color(70, 130, 180));
            button.setForeground(Color.WHITE);
            button.addActionListener(new NavigationActionListener(currentFrame, btnText));
            add(button);
        }
    }

    private class NavigationActionListener implements ActionListener {
        private JFrame currentFrame;
        private String screenName;

        public NavigationActionListener(JFrame currentFrame, String screenName) {
            this.currentFrame = currentFrame;
            this.screenName = screenName;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            switch (screenName) {
                case "Phim":
                    new Phim_GUI().setVisible(true);
                    break;
                case "Quản lý Phim":
                    new QuanLyPhim_GUI().setVisible(true);
                    break;
                case "Quản lý Suất Chiếu":
                    new QuanLySuatChieu_GUI().setVisible(true);
                    break;
                case "Quản lý Khách Hàng":
                    new QuanLyKhachHang_GUI().setVisible(true);
                    break;
                case "Quản lý Nhân Viên":
                    new QuanLyNhanVien_GUI().setVisible(true);
                    break;
                case "Hóa Đơn":
                    new HoaDon_GUI().setVisible(true);
                    break;
                case "Thống Kê":
                    new ThongKe_GUI().setVisible(true);
                    break;
            }
            currentFrame.dispose(); // Đóng màn hình hiện tại
        }
    }
}
