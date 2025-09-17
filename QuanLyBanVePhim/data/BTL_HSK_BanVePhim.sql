CREATE DATABASE QuanLyBanVePhim;
USE QuanLyBanVePhim;

-- Bảng: NhanVien (Quản lý nhân viên)
CREATE TABLE NhanVien (
  MaNhanVien INT PRIMARY KEY,
  TenNhanVien VARCHAR(100) NOT NULL,
  NgaySinh DATE NOT NULL,
  GioiTinh VARCHAR(10) NOT NULL,
  SoDienThoai VARCHAR(15) NOT NULL,
  Email VARCHAR(100),
  DiaChi VARCHAR(200)
);


-- Bảng: Phim (Quản lý phim)
CREATE TABLE Phim (
  MaPhim INT PRIMARY KEY,
  TenPhim VARCHAR(100) NOT NULL,
  TheLoai VARCHAR(50) NOT NULL,
  ThoiLuong INT NOT NULL, -- Tính bằng phút
  TrangThai VARCHAR(20) NOT NULL
);



-- Bảng: PhongChieu (Quản lý phòng chiếu)
CREATE TABLE PhongChieu (
  MaPhongChieu INT PRIMARY KEY,
  TenPhong VARCHAR(50) NOT NULL,
  SucChua INT NOT NULL
);


-- Bảng: SuatChieu (Quản lý suất chiếu)
CREATE TABLE SuatChieu (
  MaSuatChieu INT PRIMARY KEY,
  MaPhim INT NOT NULL,
  MaPhongChieu INT NOT NULL,
  GioBatDau DATETIME NOT NULL,
  GioKetThuc DATETIME NOT NULL,
  FOREIGN KEY (MaPhim) REFERENCES Phim(MaPhim),
  FOREIGN KEY (MaPhongChieu) REFERENCES PhongChieu(MaPhongChieu)
);

-- Bảng: Ghe (Quản lý ghế trong phòng chiếu)
CREATE TABLE Ghe (
  MaGhe INT PRIMARY KEY,
  MaPhongChieu INT NOT NULL,
  TrangThai VARCHAR(20) NOT NULL DEFAULT 'Trống',
  FOREIGN KEY (MaPhongChieu) REFERENCES PhongChieu(MaPhongChieu)
);

-- Bảng: Ve (Quản lý vé)
CREATE TABLE Ve (
  MaVe INT PRIMARY KEY,
  MaSuatChieu INT NOT NULL,
  MaGhe INT NOT NULL,
  GiaTien DECIMAL(10,2) NOT NULL,
  FOREIGN KEY (MaSuatChieu) REFERENCES SuatChieu(MaSuatChieu),
  FOREIGN KEY (MaGhe) REFERENCES Ghe(MaGhe)
);

-- Bảng: KhachHang (Quản lý khách hàng)
CREATE TABLE KhachHang (
  MaKhachHang INT PRIMARY KEY,
  TenKhachHang VARCHAR(100) NOT NULL,
  SoDienThoai VARCHAR(15) NOT NULL,
  Email VARCHAR(100) NOT NULL
);


-- Bảng: KhuyenMai (Quản lý khuyến mãi)
CREATE TABLE KhuyenMai (
  MaKhuyenMai INT PRIMARY KEY,
  MoTa VARCHAR(200) NOT NULL,
  PhanTramGiam DECIMAL(5,2) NOT NULL -- Phần trăm giảm giá
);

-- Bảng: HoaDon (Quản lý hóa đơn)
CREATE TABLE HoaDon (
  MaHoaDon INT PRIMARY KEY AUTO_INCREMENT,
  MaSuatChieu INT NOT NULL,
  MaGhe INT NOT NULL,
  NgayLap DATETIME NOT NULL,
  MaNhanVien INT NOT NULL,
  MaKhachHang INT NOT NULL,
  TongTien DECIMAL(10,2) NOT NULL,
  MaKhuyenMai INT NOT NULL,
  FOREIGN KEY (MaNhanVien) REFERENCES NhanVien(MaNhanVien),
  FOREIGN KEY (MaGhe) REFERENCES Ghe(MaGhe),
  FOREIGN KEY (MaKhachHang) REFERENCES KhachHang(MaKhachHang),
  FOREIGN KEY (MaKhuyenMai) REFERENCES KhuyenMai(MaKhuyenMai),
  FOREIGN KEY (MaSuatChieu) REFERENCES SuatChieu(MaSuatChieu)
);


-- Thêm dữ liệu vào bảng NhanVien
INSERT INTO NhanVien (MaNhanVien, TenNhanVien, NgaySinh, GioiTinh, SoDienThoai, Email, DiaChi)
VALUES 
(1, 'Nguyễn Văn A', '1985-02-15', 'Nam', '0912345678', 'nguyenvana@gmail.com', '123 Đường ABC, Quận 1, TP. HCM'),
(2, 'Trần Thị B', '1990-07-22', 'Nữ', '0987654321', 'tranthib@gmail.com', '456 Đường XYZ, Quận 3, TP. HCM'),
(3, 'Lê Văn C', '1988-11-05', 'Nam', '0911223344', 'levanc@gmail.com', '789 Đường DEF, Quận 5, TP. HCM'),
(4, 'Phạm Thị D', '1992-03-10', 'Nữ', '0909988776', 'phamthid@gmail.com', '101 Đường GHI, Quận 7, TP. HCM'),
(5, 'Vũ Minh E', '1987-09-12', 'Nam', '0933445566', 'vuminhe@gmail.com', '102 Đường KLM, Quận 9, TP. HCM');


-- Thêm dữ liệu vào bảng Phim
INSERT INTO Phim (MaPhim, TenPhim, TheLoai, ThoiLuong, TrangThai)
VALUES 
  (1, 'Avengers: Endgame', 'Hành động', 180, 'Đang chiếu'),
  (2, 'The Lion King', 'Hoạt hình', 118, 'Đang chiếu'),
  (3, 'Joker', 'Tâm lý', 122, 'Đang chiếu'),
  (4, 'Spider-Man: No Way Home', 'Hành động', 148, 'Đang chiếu'),
  (5, 'Frozen II', 'Hoạt hình', 103, 'Đang chiếu'),
  (6, 'Parasite', 'Kinh dị', 132, 'Ngừng chiếu'),
  (7, 'Inception', 'Khoa học viễn tưởng', 148, 'Ngừng chiếu'),
  (8, 'Titanic', 'Lãng mạn', 195, 'Ngừng chiếu'),
  (9, 'Interstellar', 'Khoa học viễn tưởng', 169, 'Ngừng chiếu'),
  (10, 'The Dark Knight', 'Hành động', 152, 'Ngừng chiếu');

-- Thêm dữ liệu vào bảng KhachHang
INSERT INTO KhachHang (MaKhachHang, TenKhachHang, SoDienThoai, Email)
VALUES 
  (1, 'Phạm Minh D', '0901234567', 'minhd@gmail.com'),
  (2, 'Ngô Thanh E', '0902345678', 'thanh.e@example.com'),
  (3, 'Vũ Hoàng F', '0903456789', 'hoang.f@example.com'),
  (4, 'Nguyễn Thị G', '0911234560', 'nguyenthig@gmail.com'),
  (5, 'Đặng Văn H', '0912234561', 'dangvanh@example.com'),
  (6, 'Trần Văn I', '0913234562', 'tranvani@example.com'),
  (7, 'Lý Thanh J', '0914234563', 'lythanhj@example.com'),
  (8, 'Phan Hoàng K', '0915234564', 'phanhoangk@example.com'),
  (9, 'Nguyễn Hoài L', '0916234565', 'nguyenhoail@example.com'),
  (10, 'Lê Ngọc M', '0917234566', 'lengocm@example.com');

-- Thêm dữ liệu vào bảng PhongChieu
INSERT INTO PhongChieu (MaPhongChieu, TenPhong, SucChua)
VALUES 
  (1, 'Phòng Chiếu 1', 50),
  (2, 'Phòng Chiếu 2', 50),
  (3, 'Phòng Chiếu 3', 50);

-- Thêm dữ liệu vào bảng KhuyenMai
INSERT INTO KhuyenMai (MaKhuyenMai, MoTa, PhanTramGiam)
VALUES (1, 'Không có', 0),
       (2, 'Giảm giá 10%', 10.00),
       (3, 'Giảm giá 20%', 20.00);


-- Thêm dữ liệu vào bảng Ghe
INSERT INTO Ghe (MaGhe, MaPhongChieu, TrangThai)
VALUES 
  -- Phòng Chiếu 1
  (1, 1, 'Đã đặt'),
  (2, 1, 'Trống'),
  (3, 1, 'Trống'),
  (4, 1, 'Trống'),
  (5, 1, 'Trống'),
  (6, 1, 'Trống'),
  (7, 1, 'Trống'),
  (8, 1, 'Trống'),
  (9, 1, 'Trống'),
  (10, 1, 'Trống'),
  (11, 1, 'Trống'),
  (12, 1, 'Trống'),
  (13, 1, 'Trống'),
  (14, 1, 'Trống'),
  (15, 1, 'Trống'),
  (16, 1, 'Trống'),
  (17, 1, 'Trống'),
  (18, 1, 'Trống'),
  (19, 1, 'Trống'),
  (20, 1, 'Trống'),
  (21, 1, 'Trống'),
  (22, 1, 'Trống'),
  (23, 1, 'Trống'),
  (24, 1, 'Trống'),
  (25, 1, 'Trống'),
  (26, 1, 'Trống'),
  (27, 1, 'Trống'),
  (28, 1, 'Trống'),
  (29, 1, 'Trống'),
  (30, 1, 'Trống'),
  (31, 1, 'Trống'),
  (32, 1, 'Trống'),
  (33, 1, 'Trống'),
  (34, 1, 'Trống'),
  (35, 1, 'Trống'),
  (36, 1, 'Trống'),
  (37, 1, 'Trống'),
  (38, 1, 'Trống'),
  (39, 1, 'Trống'),
  (40, 1, 'Trống'),
  (41, 1, 'Trống'),
  (42, 1, 'Trống'),
  (43, 1, 'Trống'),
  (44, 1, 'Trống'),
  (45, 1, 'Trống'),
  (46, 1, 'Trống'),
  (47, 1, 'Trống'),
  (48, 1, 'Trống'),
  (49, 1, 'Trống'),
  (50, 1, 'Trống'),
  -- Phòng Chiếu 2
  (51, 2, 'Trống'),
  (52, 2, 'Trống'),
  (53, 2, 'Trống'),
  (54, 2, 'Trống'),
  (55, 2, 'Trống'),
  (56, 2, 'Trống'),
  (57, 2, 'Trống'),
  (58, 2, 'Trống'),
  (59, 2, 'Trống'),
  (60, 2, 'Trống'),
  (61, 2, 'Trống'),
  (62, 2, 'Trống'),
  (63, 2, 'Trống'),
  (64, 2, 'Trống'),
  (65, 2, 'Trống'),
  (66, 2, 'Trống'),
  (67, 2, 'Trống'),
  (68, 2, 'Trống'),
  (69, 2, 'Trống'),
  (70, 2, 'Trống'),
  (71, 2, 'Trống'),
  (72, 2, 'Trống'),
  (73, 2, 'Trống'),
  (74, 2, 'Trống'),
  (75, 2, 'Trống'),
  (76, 2, 'Trống'),
  (77, 2, 'Trống'),
  (78, 2, 'Trống'),
  (79, 2, 'Trống'),
  (80, 2, 'Trống'),
  (81, 2, 'Trống'),
  (82, 2, 'Trống'),
  (83, 2, 'Trống'),
  (84, 2, 'Trống'),
  (85, 2, 'Trống'),
  (86, 2, 'Trống'),
  (87, 2, 'Trống'),
  (88, 2, 'Trống'),
  (89, 2, 'Trống'),
  (90, 2, 'Trống'),
  (91, 2, 'Trống'),
  (92, 2, 'Trống'),
  (93, 2, 'Trống'),
  (94, 2, 'Trống'),
  (95, 2, 'Trống'),
  (96, 2, 'Trống'),
  (97, 2, 'Trống'),
  (98, 2, 'Trống'),
  (99, 2, 'Trống'),
  (100, 2, 'Trống'),
  -- Phòng Chiếu 3
  (101, 3, 'Trống'),
  (102, 3, 'Trống'),
  (103, 3, 'Trống'),
  (104, 3, 'Trống'),
  (105, 3, 'Trống'),
  (106, 3, 'Trống'),
  (107, 3, 'Trống'),
  (108, 3, 'Trống'),
  (109, 3, 'Trống'),
  (110, 3, 'Trống'),
  (111, 3, 'Trống'),
  (112, 3, 'Trống'),
  (113, 3, 'Trống'),
  (114, 3, 'Trống'),
  (115, 3, 'Trống'),
  (116, 3, 'Trống'),
  (117, 3, 'Trống'),
  (118, 3, 'Trống'),
  (119, 3, 'Trống'),
  (120, 3, 'Trống'),
  (121, 3, 'Trống'),
  (122, 3, 'Trống'),
  (123, 3, 'Trống'),
  (124, 3, 'Trống'),
  (125, 3, 'Trống'),
  (126, 3, 'Trống'),
  (127, 3, 'Trống'),
  (128, 3, 'Trống'),
  (129, 3, 'Trống'),
  (130, 3, 'Trống'),
  (131, 3, 'Trống'),
  (132, 3, 'Trống'),
  (133, 3, 'Trống'),
  (134, 3, 'Trống'),
  (135, 3, 'Trống'),
  (136, 3, 'Trống'),
  (137, 3, 'Trống'),
  (138, 3, 'Trống'),
  (139, 3, 'Trống'),
  (140, 3, 'Trống'),
  (141, 3, 'Trống'),
  (142, 3, 'Trống'),
  (143, 3, 'Trống'),
  (144, 3, 'Trống'),
  (145, 3, 'Trống'),
  (146, 3, 'Trống'),
  (147, 3, 'Trống'),
  (148, 3, 'Trống'),
  (149, 3, 'Trống'),
  (150, 3, 'Trống');
  
  
  INSERT INTO SuatChieu (MaSuatChieu, MaPhim, MaPhongChieu, GioBatDau, GioKetThuc) VALUES
  (1, 1, 1, '2024-11-28 22:48:11', '2024-11-29 01:48:11'),
  (2, 1, 2, '2024-11-28 22:48:24', '2024-11-29 01:48:24'),
  (3, 1, 3, '2024-11-28 22:48:32', '2024-11-29 01:48:32'),
  (4, 2, 1, '2024-11-29 22:48:43', '2024-11-30 00:46:43'),
  (5, 2, 2, '2024-11-29 22:48:50', '2024-11-30 00:46:50'),
  (6, 3, 1, '2024-11-30 22:49:09', '2024-12-01 00:51:09'),
  (7, 3, 2, '2024-11-30 22:49:19', '2024-12-01 00:51:19'),
  (8, 3, 3, '2024-11-30 22:49:35', '2024-12-01 00:51:35');