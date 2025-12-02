package ui;

import dao.SiswaDAO;
import models.Admin;
import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {
    private Admin admin;
    private SiswaDAO siswaDAO;
    private JLabel totalSiswaLabel, siswaLakiLabel, siswaPerempuanLabel, kelasTerbanyakLabel;
    
    public DashboardFrame(Admin admin) {
        this.admin = admin;
        this.siswaDAO = new SiswaDAO();
        initComponents();
        updateDashboard();
    }
    
    private void initComponents() {
        setTitle("Sistem Pengelolaan Data Sekolah");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        
        // Menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.addActionListener(e -> logout());
        fileMenu.add(logoutItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
        
        // Tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Tab 1: Dashboard
        tabbedPane.addTab("Dashboard", createDashboardPanel());
        
        // Tab 2: Data Siswa
        tabbedPane.addTab("Data Siswa", new DataSiswaPanel());
        
        // Tab 3: Laporan
        tabbedPane.addTab("Laporan", new LaporanPanel());
        
        // Tab 4: Admin
        tabbedPane.addTab("Admin", new AdminPanel(admin));
        
        add(tabbedPane);
    }
    
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 247, 250));
        
        // Header
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel titleLabel = new JLabel("Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(new Color(44, 62, 80));
        headerPanel.add(titleLabel);
        
        // Stats panel
        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        statsPanel.setBackground(new Color(245, 247, 250));
        
        // Stat card 1: Total Siswa
        statsPanel.add(createStatCard("Total Siswa", "0", "Jumlah siswa terdaftar", new Color(52, 152, 219)));
        
        // Stat card 2: Siswa Laki-laki
        statsPanel.add(createStatCard("Siswa Laki-laki", "0", "Jumlah siswa laki-laki", new Color(46, 204, 113)));
        
        // Stat card 3: Siswa Perempuan
        statsPanel.add(createStatCard("Siswa Perempuan", "0", "Jumlah siswa perempuan", new Color(155, 89, 182)));
        
        // Stat card 4: Kelas Terbanyak
        statsPanel.add(createStatCard("Kelas Terbanyak", "-", "Kelas dengan siswa terbanyak", new Color(230, 126, 34)));
        
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(statsPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createStatCard(String title, String value, String description, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setForeground(new Color(100, 100, 100));
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        valueLabel.setForeground(color);
        
        JLabel descLabel = new JLabel(description);
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLabel.setForeground(new Color(150, 150, 150));
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        card.add(descLabel, BorderLayout.SOUTH);
        
        // Store references for updating
        switch(title) {
            case "Total Siswa": totalSiswaLabel = valueLabel; break;
            case "Siswa Laki-laki": siswaLakiLabel = valueLabel; break;
            case "Siswa Perempuan": siswaPerempuanLabel = valueLabel; break;
            case "Kelas Terbanyak": kelasTerbanyakLabel = valueLabel; break;
        }
        
        return card;
    }
    
    private void updateDashboard() {
        int total = siswaDAO.getTotalSiswa();
        int laki = siswaDAO.getSiswaLaki();
        int perempuan = siswaDAO.getSiswaPerempuan();
        String kelasTerbanyak = siswaDAO.getKelasTerbanyak();
        
        if (totalSiswaLabel != null) totalSiswaLabel.setText(String.valueOf(total));
        if (siswaLakiLabel != null) siswaLakiLabel.setText(String.valueOf(laki));
        if (siswaPerempuanLabel != null) siswaPerempuanLabel.setText(String.valueOf(perempuan));
        if (kelasTerbanyakLabel != null) kelasTerbanyakLabel.setText(kelasTerbanyak);
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Apakah Anda yakin ingin logout?", 
            "Konfirmasi Logout", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            new LoginFrame().setVisible(true);
        }
    }
    
    // Inner class untuk Data Siswa Panel
    class DataSiswaPanel extends JPanel {
        private JTable siswaTable;
        private SiswaTableModel tableModel;
        
        public DataSiswaPanel() {
            initComponents();
            loadData();
        }
        
        private void initComponents() {
            setLayout(new BorderLayout());
            
            // Header dengan tombol
            JPanel headerPanel = new JPanel(new BorderLayout());
            headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            JLabel titleLabel = new JLabel("Data Siswa");
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
            
            JButton addButton = new JButton("Tambah Data Siswa");
            addButton.setBackground(new Color(52, 152, 219));
            addButton.setForeground(Color.WHITE);
            addButton.addActionListener(e -> showAddEditDialog(null));
            
            headerPanel.add(titleLabel, BorderLayout.WEST);
            headerPanel.add(addButton, BorderLayout.EAST);
            
            // Search panel
            JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JTextField searchField = new JTextField(20);
            JButton searchButton = new JButton("Cari");
            searchButton.addActionListener(e -> searchData(searchField.getText()));
            
            searchPanel.add(new JLabel("Cari:"));
            searchPanel.add(searchField);
            searchPanel.add(searchButton);
            searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
            
            // Table
            tableModel = new SiswaTableModel();
            siswaTable = new JTable(tableModel);
            JScrollPane scrollPane = new JScrollPane(siswaTable);
            
            // Add popup menu for table
            JPopupMenu popupMenu = new JPopupMenu();
            JMenuItem editItem = new JMenuItem("Edit");
            JMenuItem deleteItem = new JMenuItem("Hapus");
            
            editItem.addActionListener(e -> editSelectedSiswa());
            deleteItem.addActionListener(e -> deleteSelectedSiswa());
            
            popupMenu.add(editItem);
            popupMenu.add(deleteItem);
            
            siswaTable.setComponentPopupMenu(popupMenu);
            
            add(headerPanel, BorderLayout.NORTH);
            add(searchPanel, BorderLayout.CENTER);
            add(scrollPane, BorderLayout.SOUTH);
        }
        
        private void loadData() {
            tableModel.setData(siswaDAO.getAllSiswa());
            updateDashboard();
        }
        
        private void searchData(String keyword) {
            tableModel.setData(siswaDAO.searchSiswa(keyword));
        }
        
        private void showAddEditDialog(models.Siswa siswa) {
            JDialog dialog = new JDialog((Frame)SwingUtilities.getWindowAncestor(this), 
                siswa == null ? "Tambah Data Siswa" : "Edit Data Siswa", 
                true);
            dialog.setSize(400, 400);
            dialog.setLocationRelativeTo(this);
            
            JPanel panel = new JPanel(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(5, 5, 5, 5);
            gbc.fill = GridBagConstraints.HORIZONTAL;
            
            // NIS
            gbc.gridx = 0; gbc.gridy = 0;
            panel.add(new JLabel("NIS:"), gbc);
            
            gbc.gridx = 1; gbc.gridy = 0;
            JTextField nisField = new JTextField(20);
            panel.add(nisField, gbc);
            
            // Nama
            gbc.gridx = 0; gbc.gridy = 1;
            panel.add(new JLabel("Nama:"), gbc);
            
            gbc.gridx = 1; gbc.gridy = 1;
            JTextField namaField = new JTextField(20);
            panel.add(namaField, gbc);
            
            // Kelas
            gbc.gridx = 0; gbc.gridy = 2;
            panel.add(new JLabel("Kelas:"), gbc);
            
            gbc.gridx = 1; gbc.gridy = 2;
            JComboBox<String> kelasCombo = new JComboBox<>(new String[]{
                "10A", "10B", "10C", "11A", "11B", "11C", "12A", "12B", "12C"
            });
            panel.add(kelasCombo, gbc);
            
            // Alamat
            gbc.gridx = 0; gbc.gridy = 3;
            panel.add(new JLabel("Alamat:"), gbc);
            
            gbc.gridx = 1; gbc.gridy = 3;
            JTextArea alamatArea = new JTextArea(3, 20);
            panel.add(new JScrollPane(alamatArea), gbc);
            
            // Jenis Kelamin
            gbc.gridx = 0; gbc.gridy = 4;
            panel.add(new JLabel("Jenis Kelamin:"), gbc);
            
            gbc.gridx = 1; gbc.gridy = 4;
            JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JRadioButton lakiRadio = new JRadioButton("Laki-laki");
            JRadioButton perempuanRadio = new JRadioButton("Perempuan");
            ButtonGroup genderGroup = new ButtonGroup();
            genderGroup.add(lakiRadio);
            genderGroup.add(perempuanRadio);
            genderPanel.add(lakiRadio);
            genderPanel.add(perempuanRadio);
            panel.add(genderPanel, gbc);
            
            // Jika edit, isi data
            if (siswa != null) {
                nisField.setText(siswa.getNis());
                namaField.setText(siswa.getNama());
                kelasCombo.setSelectedItem(siswa.getKelas());
                alamatArea.setText(siswa.getAlamat());
                if (siswa.getJenisKelamin().equals("L")) {
                    lakiRadio.setSelected(true);
                } else {
                    perempuanRadio.setSelected(true);
                }
            }
            
            // Buttons
            gbc.gridx = 0; gbc.gridy = 5;
            gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.EAST;
            
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton cancelButton = new JButton("Batal");
            JButton saveButton = new JButton("Simpan");
            
            cancelButton.addActionListener(e -> dialog.dispose());
            saveButton.addActionListener(e -> {
                if (saveSiswa(siswa, nisField.getText(), namaField.getText(), 
                    (String)kelasCombo.getSelectedItem(), alamatArea.getText(),
                    lakiRadio.isSelected() ? "L" : "P")) {
                    dialog.dispose();
                    loadData();
                }
            });
            
            buttonPanel.add(cancelButton);
            buttonPanel.add(saveButton);
            panel.add(buttonPanel, gbc);
            
            dialog.add(panel);
            dialog.setVisible(true);
        }
        
        private boolean saveSiswa(models.Siswa oldSiswa, String nis, String nama, 
                                String kelas, String alamat, String jenisKelamin) {
            if (nis.isEmpty() || nama.isEmpty() || alamat.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field harus diisi!");
                return false;
            }
            
            models.Siswa newSiswa = new models.Siswa(nis, nama, kelas, alamat, jenisKelamin);
            
            if (oldSiswa == null) {
                // Tambah baru
                return siswaDAO.addSiswa(newSiswa);
            } else {
                // Edit
                return siswaDAO.updateSiswa(oldSiswa.getNis(), newSiswa);
            }
        }
        
        private void editSelectedSiswa() {
            int row = siswaTable.getSelectedRow();
            if (row >= 0) {
                models.Siswa siswa = tableModel.getData().get(row);
                showAddEditDialog(siswa);
            }
        }
        
        private void deleteSelectedSiswa() {
            int row = siswaTable.getSelectedRow();
            if (row >= 0) {
                int confirm = JOptionPane.showConfirmDialog(this,
                    "Apakah Anda yakin ingin menghapus data siswa ini?",
                    "Konfirmasi Hapus",
                    JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    models.Siswa siswa = tableModel.getData().get(row);
                    if (siswaDAO.deleteSiswa(siswa.getNis())) {
                        loadData();
                    }
                }
            }
        }
    }
    
    // Table Model untuk Data Siswa
    class SiswaTableModel extends javax.swing.table.AbstractTableModel {
        private java.util.List<models.Siswa> data;
        private final String[] columnNames = {"NIS", "Nama", "Kelas", "Alamat", "Jenis Kelamin"};
        
        public SiswaTableModel() {
            data = new java.util.ArrayList<>();
        }
        
        public void setData(java.util.List<models.Siswa> data) {
            this.data = data;
            fireTableDataChanged();
        }
        
        public java.util.List<models.Siswa> getData() {
            return data;
        }
        
        @Override
        public int getRowCount() {
            return data.size();
        }
        
        @Override
        public int getColumnCount() {
            return columnNames.length;
        }
        
        @Override
        public String getColumnName(int column) {
            return columnNames[column];
        }
        
        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            models.Siswa siswa = data.get(rowIndex);
            switch (columnIndex) {
                case 0: return siswa.getNis();
                case 1: return siswa.getNama();
                case 2: return siswa.getKelas();
                case 3: return siswa.getAlamat();
                case 4: return siswa.getJenisKelamin().equals("L") ? "Laki-laki" : "Perempuan";
                default: return null;
            }
        }
    }
    
    // Inner class untuk Laporan Panel
    class LaporanPanel extends JPanel {
        public LaporanPanel() {
            initComponents();
        }
        
        private void initComponents() {
            setLayout(new BorderLayout());
            
            // Header
            JPanel headerPanel = new JPanel(new BorderLayout());
            headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            JLabel titleLabel = new JLabel("Laporan Data Siswa");
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
            
            JButton printButton = new JButton("Cetak Laporan");
            printButton.addActionListener(e -> printReport());
            
            headerPanel.add(titleLabel, BorderLayout.WEST);
            headerPanel.add(printButton, BorderLayout.EAST);
            
            // Table untuk laporan
            SiswaTableModel tableModel = new SiswaTableModel();
            tableModel.setData(siswaDAO.getAllSiswa());
            
            JTable reportTable = new JTable(tableModel);
            JScrollPane scrollPane = new JScrollPane(reportTable);
            
            add(headerPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }
        
        private void printReport() {
            try {
                reportTable.print();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error saat mencetak: " + e.getMessage());
            }
        }
    }
    
    // Inner class untuk Admin Panel
    class AdminPanel extends JPanel {
        private Admin admin;
        private AdminDAO adminDAO;
        
        public AdminPanel(Admin admin) {
            this.admin = admin;
            this.adminDAO = new AdminDAO();
            initComponents();
        }
        
        private void initComponents() {
            setLayout(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10, 10, 10, 10);
            gbc.fill = GridBagConstraints.HORIZONTAL;
            
            JLabel titleLabel = new JLabel("Profil Admin");
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
            gbc.gridx = 0; gbc.gridy = 0;
            gbc.gridwidth = 2;
            add(titleLabel, gbc);
            
            // Form fields
            gbc.gridwidth = 1;
            gbc.gridx = 0; gbc.gridy = 1;
            add(new JLabel("Nama:"), gbc);
            
            gbc.gridx = 1; gbc.gridy = 1;
            JTextField namaField = new JTextField(20);
            namaField.setText(admin.getNama());
            add(namaField, gbc);
            
            gbc.gridx = 0; gbc.gridy = 2;
            add(new JLabel("Username:"), gbc);
            
            gbc.gridx = 1; gbc.gridy = 2;
            JTextField usernameField = new JTextField(20);
            usernameField.setText(admin.getUsername());
            add(usernameField, gbc);
            
            gbc.gridx = 0; gbc.gridy = 3;
            add(new JLabel("Password Baru:"), gbc);
            
            gbc.gridx = 1; gbc.gridy = 3;
            JPasswordField passwordField = new JPasswordField(20);
            add(passwordField, gbc);
            
            gbc.gridx = 0; gbc.gridy = 4;
            add(new JLabel("Konfirmasi Password:"), gbc);
            
            gbc.gridx = 1; gbc.gridy = 4;
            JPasswordField confirmField = new JPasswordField(20);
            add(confirmField, gbc);
            
            // Save button
            gbc.gridx = 1; gbc.gridy = 5;
            gbc.anchor = GridBagConstraints.EAST;
            JButton saveButton = new JButton("Simpan Perubahan");
            saveButton.addActionListener(e -> saveAdminChanges(
                namaField.getText(),
                usernameField.getText(),
                new String(passwordField.getPassword()),
                new String(confirmField.getPassword())
            ));
            add(saveButton, gbc);
        }
        
        private void saveAdminChanges(String nama, String username, 
                                     String password, String confirmPassword) {
            if (nama.isEmpty() || username.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama dan username harus diisi!");
                return;
            }
            
            if (!password.isEmpty()) {
                if (!password.equals(confirmPassword)) {
                    JOptionPane.showMessageDialog(this, "Konfirmasi password tidak sesuai!");
                    return;
                }
                admin.setPassword(password);
            }
            
            admin.setNama(nama);
            admin.setUsername(username);
            
            if (adminDAO.updateAdmin(admin)) {
                JOptionPane.showMessageDialog(this, "Profil admin berhasil diperbarui!");
            } else {
                JOptionPane.showMessageDialog(this, "Gagal memperbarui profil!");
            }
        }
    }
}