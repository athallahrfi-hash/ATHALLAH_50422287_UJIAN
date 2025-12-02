-- database.sql
CREATE DATABASE IF NOT EXISTS sekolah_db;
USE sekolah_db;

CREATE TABLE IF NOT EXISTS admin (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nama VARCHAR(100) NOT NULL,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS siswa (
    nis VARCHAR(20) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    kelas VARCHAR(10) NOT NULL,
    alamat TEXT,
    jenis_kelamin ENUM('L', 'P') NOT NULL
);

INSERT INTO admin (nama, username, password) VALUES 
('Administrator', 'admin', 'admin123');

INSERT INTO siswa (nis, nama, kelas, alamat, jenis_kelamin) VALUES
('2023001', 'Ahmad Rizki', '10A', 'Jl. Merdeka No. 10', 'L'),
('2023002', 'Sari Indah', '10A', 'Jl. Pahlawan No. 5', 'P'),
('2023003', 'Budi Santoso', '10B', 'Jl. Sudirman No. 15', 'L'),
('2023004', 'Dewi Lestari', '11A', 'Jl. Diponegoro No. 20', 'P'),
('2023005', 'Fajar Nugroho', '12C', 'Jl. Gatot Subroto No. 8', 'L');