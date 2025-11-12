package appcuaca;

import java.awt.event.ItemEvent;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashSet;
import java.util.Set;

public class FormCuaca extends javax.swing.JFrame {
    private final Path FAVORIT_PATH = Paths.get(System.getProperty("user.home"), ".cekcuaca_favorit.txt");
    private final Set<String> favoritSet = new LinkedHashSet<>(); // simpan unik & urut
    
    private DefaultTableModel modelRiwayat;

    public FormCuaca() {
    initComponents();
    setLocationRelativeTo(null);

    loadFavoritDariFile();   // <<< MUAT FAVORIT DARI FILE
    initComboKotaFavorit();  // <<< ISI COMBO DARI SET
    initTabelRiwayat();
}



    private void tambahKeRiwayat(WeatherInfo info) {
    if (modelRiwayat == null) return;

    String waktu = new SimpleDateFormat("dd-MM-yyyy HH:mm").format(new Date());
    modelRiwayat.addRow(new Object[]{
        waktu,
        info.getKota(),
        String.format("%.1f", info.getSuhu()),
        info.getDeskripsi()
    });
}

    private void setIconCuaca(String deskripsiLower) {
    String iconName = "cerah.png"; // default

    if (deskripsiLower.contains("hujan") || deskripsiLower.contains("rain")) {
        iconName = "hujan.png";
    } else if (deskripsiLower.contains("awan") || deskripsiLower.contains("cloud")) {
        iconName = "berawan.png";
    } else if (deskripsiLower.contains("storm") || deskripsiLower.contains("thunder")) {
        iconName = "badai.png";
    } else if (deskripsiLower.contains("snow")) {
        iconName = "salju.png";
    }

    try {
        ImageIcon icon = new ImageIcon(
            getClass().getResource("/appcuaca/icon/" + iconName)
        );
        lblIconCuaca.setIcon(icon);
    } catch (Exception e) {
        lblIconCuaca.setIcon(null); // kalau gambar gak ketemu
    }
    
    
    
}


  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelHeader = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        panelMain = new javax.swing.JPanel();
        panelInput = new javax.swing.JPanel();
        lblNamaKota = new javax.swing.JLabel();
        txtKota = new javax.swing.JTextField();
        btnCekCuaca = new javax.swing.JButton();
        lblKotaFavorit = new javax.swing.JLabel();
        cmbKotaFavorit = new javax.swing.JComboBox<>();
        btnTambahFavorit = new javax.swing.JButton();
        btnHapusFavorit = new javax.swing.JButton();
        panelHasil = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        lblKota = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lblSuhu = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lblDeskripsi = new javax.swing.JLabel();
        lblIconCuaca = new javax.swing.JLabel();
        panelBottom = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblRiwayat = new javax.swing.JTable();
        btnSimpanCSV = new javax.swing.JButton();
        btnMuatCSV = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Aplikasi Cek Cuaca");
        setResizable(false);

        panelHeader.setBackground(new java.awt.Color(255, 255, 255));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblJudul.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJudul.setText("APLIKASI CEK CUACA");

        javax.swing.GroupLayout panelHeaderLayout = new javax.swing.GroupLayout(panelHeader);
        panelHeader.setLayout(panelHeaderLayout);
        panelHeaderLayout.setHorizontalGroup(
            panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHeaderLayout.createSequentialGroup()
                .addGap(350, 350, 350)
                .addComponent(lblJudul)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelHeaderLayout.setVerticalGroup(
            panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelHeaderLayout.createSequentialGroup()
                .addGap(0, 12, Short.MAX_VALUE)
                .addComponent(lblJudul))
        );

        panelInput.setBackground(new java.awt.Color(255, 255, 255));
        panelInput.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        lblNamaKota.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblNamaKota.setText("Kota");

        btnCekCuaca.setText("Cek Cuaca");
        btnCekCuaca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCekCuacaActionPerformed(evt);
            }
        });

        lblKotaFavorit.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblKotaFavorit.setText("Kota Favorit");

        cmbKotaFavorit.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbKotaFavoritItemStateChanged(evt);
            }
        });

        btnTambahFavorit.setText("Tambah ke Favorit");
        btnTambahFavorit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahFavoritActionPerformed(evt);
            }
        });

        btnHapusFavorit.setText("Hapus Favorit");
        btnHapusFavorit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusFavoritActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelInputLayout = new javax.swing.GroupLayout(panelInput);
        panelInput.setLayout(panelInputLayout);
        panelInputLayout.setHorizontalGroup(
            panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInputLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelInputLayout.createSequentialGroup()
                        .addGap(107, 107, 107)
                        .addComponent(btnTambahFavorit)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnHapusFavorit))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelInputLayout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(btnCekCuaca))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelInputLayout.createSequentialGroup()
                        .addComponent(lblNamaKota)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtKota, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelInputLayout.createSequentialGroup()
                        .addComponent(lblKotaFavorit)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cmbKotaFavorit, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(52, Short.MAX_VALUE))
        );
        panelInputLayout.setVerticalGroup(
            panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInputLayout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNamaKota)
                    .addComponent(txtKota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCekCuaca)
                .addGap(37, 37, 37)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKotaFavorit)
                    .addComponent(cmbKotaFavorit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambahFavorit)
                    .addComponent(btnHapusFavorit))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelHasil.setBackground(new java.awt.Color(255, 255, 255));
        panelHasil.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setText("Kota :");

        lblKota.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Suhu :");

        lblSuhu.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setText("Kondisi :");

        lblDeskripsi.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        lblIconCuaca.setBackground(new java.awt.Color(255, 255, 255));
        lblIconCuaca.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        javax.swing.GroupLayout panelHasilLayout = new javax.swing.GroupLayout(panelHasil);
        panelHasil.setLayout(panelHasilLayout);
        panelHasilLayout.setHorizontalGroup(
            panelHasilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHasilLayout.createSequentialGroup()
                .addGroup(panelHasilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelHasilLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addGroup(panelHasilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelHasilLayout.createSequentialGroup()
                                .addGroup(panelHasilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel2))
                                .addGap(36, 36, 36)
                                .addGroup(panelHasilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblKota, javax.swing.GroupLayout.DEFAULT_SIZE, 329, Short.MAX_VALUE)
                                    .addComponent(lblSuhu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(panelHasilLayout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(lblDeskripsi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelHasilLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblIconCuaca, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        panelHasilLayout.setVerticalGroup(
            panelHasilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHasilLayout.createSequentialGroup()
                .addContainerGap(41, Short.MAX_VALUE)
                .addGroup(panelHasilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(lblKota))
                .addGap(18, 18, 18)
                .addGroup(panelHasilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(lblSuhu))
                .addGap(18, 18, 18)
                .addGroup(panelHasilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(lblDeskripsi))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblIconCuaca, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        panelBottom.setBackground(new java.awt.Color(255, 255, 255));
        panelBottom.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("TABEL RIWAYAT CUACA");

        tblRiwayat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Waktu", "Kota", "Suhu (°C)", "Kondisi"
            }
        ));
        jScrollPane1.setViewportView(tblRiwayat);

        btnSimpanCSV.setText("Simpan ke CSV");
        btnSimpanCSV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanCSVActionPerformed(evt);
            }
        });

        btnMuatCSV.setText("Muat dari CSV");
        btnMuatCSV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMuatCSVActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBottomLayout = new javax.swing.GroupLayout(panelBottom);
        panelBottom.setLayout(panelBottomLayout);
        panelBottomLayout.setHorizontalGroup(
            panelBottomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBottomLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(btnSimpanCSV)
                .addGap(18, 18, 18)
                .addComponent(btnMuatCSV)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBottomLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(334, 334, 334))
        );
        panelBottomLayout.setVerticalGroup(
            panelBottomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBottomLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBottomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpanCSV)
                    .addComponent(btnMuatCSV))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelMainLayout = new javax.swing.GroupLayout(panelMain);
        panelMain.setLayout(panelMainLayout);
        panelMainLayout.setHorizontalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addComponent(panelInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelHasil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(panelBottom, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        panelMainLayout.setVerticalGroup(
            panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMainLayout.createSequentialGroup()
                .addGroup(panelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelHasil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelInput, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelBottom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCekCuacaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCekCuacaActionPerformed
        String kotaInput = txtKota.getText().trim();
    String kotaCombo = null;

    if (cmbKotaFavorit.getSelectedIndex() > 0) {
        kotaCombo = cmbKotaFavorit.getSelectedItem().toString();
    }

    String kota;
    if (!kotaInput.isEmpty()) {
        kota = kotaInput;
    } else if (kotaCombo != null) {
        kota = kotaCombo;
    } else {
        JOptionPane.showMessageDialog(this,
                "Isi nama kota atau pilih dari kota favorit.",
                "Input belum lengkap",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    try {
        WeatherInfo info = WeatherService.getWeather(kota);

        lblKota.setText(info.getKota());
        lblSuhu.setText(String.format("%.1f °C", info.getSuhu()));
        lblDeskripsi.setText(info.getDeskripsi());

        setIconCuaca(info.getDeskripsi().toLowerCase());
        tambahKeRiwayat(info);

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
                "Gagal mengambil data cuaca:\n" + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }

    }//GEN-LAST:event_btnCekCuacaActionPerformed

    private void cmbKotaFavoritItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbKotaFavoritItemStateChanged
         if (evt.getStateChange() == ItemEvent.SELECTED) {
        if (cmbKotaFavorit.getSelectedIndex() > 0) {
            String kota = cmbKotaFavorit.getSelectedItem().toString();
            txtKota.setText(kota);
        }
    }
         
    }//GEN-LAST:event_cmbKotaFavoritItemStateChanged

    private void btnSimpanCSVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanCSVActionPerformed
        if (modelRiwayat == null || modelRiwayat.getRowCount() == 0) {
        JOptionPane.showMessageDialog(this,
                "Belum ada data riwayat untuk disimpan.",
                "Info",
                JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
    int result = chooser.showSaveDialog(this);
    if (result == javax.swing.JFileChooser.APPROVE_OPTION) {
        java.io.File file = chooser.getSelectedFile();
        try (java.io.PrintWriter pw = new java.io.PrintWriter(file)) {
            pw.println("waktu,kota,suhu,kondisi");
            for (int i = 0; i < modelRiwayat.getRowCount(); i++) {
                String waktu = modelRiwayat.getValueAt(i, 0).toString();
                String kota = modelRiwayat.getValueAt(i, 1).toString();
                String suhu = modelRiwayat.getValueAt(i, 2).toString();
                String kondisi = modelRiwayat.getValueAt(i, 3).toString();
                pw.println(waktu + "," + kota + "," + suhu + "," + kondisi);
            }
            JOptionPane.showMessageDialog(this,
                    "Data berhasil disimpan ke file:\n" + file.getAbsolutePath(),
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menyimpan file:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    }//GEN-LAST:event_btnSimpanCSVActionPerformed

    private void btnMuatCSVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMuatCSVActionPerformed
         if (modelRiwayat == null) return;

    javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
    int result = chooser.showOpenDialog(this);
    if (result == javax.swing.JFileChooser.APPROVE_OPTION) {
        java.io.File file = chooser.getSelectedFile();
        try (java.io.BufferedReader br = new java.io.BufferedReader(
                new java.io.FileReader(file))) {

            modelRiwayat.setRowCount(0);

            String line;
            boolean firstLine = true;
            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    modelRiwayat.addRow(new Object[]{
                        parts[0], parts[1], parts[2], parts[3]
                    });
                }
            }

            JOptionPane.showMessageDialog(this,
                    "Data berhasil dimuat dari file:\n" + file.getAbsolutePath(),
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal memuat file:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    
    }//GEN-LAST:event_btnMuatCSVActionPerformed

    private void btnTambahFavoritActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahFavoritActionPerformed
        String kota = txtKota.getText().trim();
    if (kota.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Isi nama kota di textfield sebelum menambah ke favorit.",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Cek duplikat di set
    boolean baruDitambah = favoritSet.add(kota); // true jika memang baru

    if (baruDitambah) {
        // Tambah ke combobox
        cmbKotaFavorit.addItem(kota);

        // Simpan permanen
        simpanFavoritKeFile();

        JOptionPane.showMessageDialog(this,
                "Kota \"" + kota + "\" ditambahkan ke favorit.",
                "Info",
                JOptionPane.INFORMATION_MESSAGE);
    } else {
        JOptionPane.showMessageDialog(this,
                "Kota sudah ada di daftar favorit.",
                "Info",
                JOptionPane.INFORMATION_MESSAGE);
    }
    
    }//GEN-LAST:event_btnTambahFavoritActionPerformed

    private void btnHapusFavoritActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusFavoritActionPerformed
         String target = null;

    // Prioritas 1: item yang dipilih di combo (bukan placeholder)
    if (cmbKotaFavorit.getSelectedIndex() > 0) {
        target = String.valueOf(cmbKotaFavorit.getSelectedItem()).trim();
    }

    // Prioritas 2: kalau combo belum dipilih, pakai txtKota
    if ((target == null || target.isEmpty()) && txtKota != null) {
        String fromText = txtKota.getText().trim();
        if (!fromText.isEmpty() && !fromText.equalsIgnoreCase("-- Pilih kota favorit --")) {
            target = fromText;
        }
    }

    // Validasi input
    if (target == null || target.isEmpty() || target.equals("-- Pilih kota favorit --")) {
        javax.swing.JOptionPane.showMessageDialog(this,
                "Pilih kota di daftar favorit atau isi nama kota pada text field.",
                "Tidak ada kota yang dipilih",
                javax.swing.JOptionPane.WARNING_MESSAGE);
        return;
    }

    // 2) Pastikan kota memang ada di favorit
    boolean ada = favoritSet.contains(target);
    if (!ada) {
        javax.swing.JOptionPane.showMessageDialog(this,
                "Kota \"" + target + "\" tidak ditemukan di daftar favorit.",
                "Info",
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    // 3) Konfirmasi
    int ok = javax.swing.JOptionPane.showConfirmDialog(this,
            "Hapus kota \"" + target + "\" dari favorit?",
            "Konfirmasi Hapus",
            javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.QUESTION_MESSAGE);

    if (ok != javax.swing.JOptionPane.YES_OPTION) return;

    // 4) Hapus dari Set (data), lalu simpan ke file
    favoritSet.remove(target);
    simpanFavoritKeFile();

    // 5) Refresh tampilan combo agar sinkron dengan data
    initComboKotaFavorit();

    // 6) Bereskan UI kecil-kecilan
    if (txtKota.getText().trim().equalsIgnoreCase(target)) {
        txtKota.setText("");
    }
    cmbKotaFavorit.setSelectedIndex(0); // kembali ke placeholder

    javax.swing.JOptionPane.showMessageDialog(this,
            "Kota \"" + target + "\" telah dihapus dari favorit.",
            "Sukses",
            javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnHapusFavoritActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FormCuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormCuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormCuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormCuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new FormCuaca().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCekCuaca;
    private javax.swing.JButton btnHapusFavorit;
    private javax.swing.JButton btnMuatCSV;
    private javax.swing.JButton btnSimpanCSV;
    private javax.swing.JButton btnTambahFavorit;
    private javax.swing.JComboBox<String> cmbKotaFavorit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDeskripsi;
    private javax.swing.JLabel lblIconCuaca;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKota;
    private javax.swing.JLabel lblKotaFavorit;
    private javax.swing.JLabel lblNamaKota;
    private javax.swing.JLabel lblSuhu;
    private javax.swing.JPanel panelBottom;
    private javax.swing.JPanel panelHasil;
    private javax.swing.JPanel panelHeader;
    private javax.swing.JPanel panelInput;
    private javax.swing.JPanel panelMain;
    private javax.swing.JTable tblRiwayat;
    private javax.swing.JTextField txtKota;
    // End of variables declaration//GEN-END:variables

    private void initComboKotaFavorit() {
    cmbKotaFavorit.removeAllItems();
    cmbKotaFavorit.addItem("-- Pilih kota favorit --");

    // item default (opsional)
    if (favoritSet.isEmpty()) {
        favoritSet.add("Banjarmasin");
        favoritSet.add("Jakarta");
        favoritSet.add("Bandung");
        favoritSet.add("Surabaya");
    }

    // isi dari set (unik)
    for (String k : favoritSet) {
        cmbKotaFavorit.addItem(k);
    }
}


    private void initTabelRiwayat() {
    modelRiwayat = new javax.swing.table.DefaultTableModel(
            new String[]{"Waktu", "Kota", "Suhu (°C)", "Kondisi"}, 0
    );
    tblRiwayat.setModel(modelRiwayat);
}

   private void loadFavoritDariFile() {
    try {
        if (Files.exists(FAVORIT_PATH)) {
            for (String line : Files.readAllLines(FAVORIT_PATH, StandardCharsets.UTF_8)) {
                String kota = line.trim();
                if (!kota.isEmpty()) {
                    favoritSet.add(kota);
                }
            }
        } else {
            // buat file kosong pertama kali (opsional)
            Files.createFile(FAVORIT_PATH);
        }
    } catch (IOException e) {
        // Tidak fatal, cukup log
        System.err.println("Gagal memuat favorit: " + e.getMessage());
    }
}

    private void simpanFavoritKeFile() {
        try {
            Files.write(FAVORIT_PATH, favoritSet, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.err.println("Gagal menyimpan favorit: " + e.getMessage());
            // opsional: beri tahu user
            // JOptionPane.showMessageDialog(this, "Gagal menyimpan favorit:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
}

    
}
